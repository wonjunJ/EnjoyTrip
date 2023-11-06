package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.dto.Paging;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.service.BoardService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/board")
@Api(value = "SSAFY" , tags = {"Board"})
public class BoardController {
    private BoardService boardService;
    @Autowired
    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @Value("${file.path}")
    private String uploadPath;

    @Value("${file.path.upload-images}")
    private String uploadImagePath;

    @Value("${file.path.upload-files}")
    private String uploadFilePath;

    @ApiOperation(value = "게시판 글쓰기", response = Map.class)
    @PostMapping("/write")
    public ResponseEntity<?> write(@RequestBody Board boardDto, @RequestParam(value = "upfile", required = false) MultipartFile[] files, HttpSession session, Authentication authentication) {
        try{
//            User memberDto = (User) session.getAttribute("userinfo");
//            boardDto.setUser_id(memberDto.getUser_id());
            boardDto.setUser_id(authentication.getName());
            System.out.println(authentication.getName());

            if (files != null && !files[0].isEmpty()) {
                String today = new SimpleDateFormat("yyMMdd").format(new Date());
                String saveFolder = uploadPath + File.separator + today;
                //logger.debug("저장 폴더 : {}", saveFolder);
                File folder = new File(saveFolder);
                if (!folder.exists())
                    folder.mkdirs();
                List<FileInfo> fileInfos = new ArrayList<FileInfo>();
                for (MultipartFile mfile : files) {
                    FileInfo fileInfoDto = new FileInfo();
                    String originalFileName = mfile.getOriginalFilename();
                    if (originalFileName != null && !originalFileName.isEmpty()) {
                        String saveFileName = UUID.randomUUID().toString()
                                + originalFileName.substring(originalFileName.lastIndexOf('.')); //파일 확장자를 뽑아내기 위해
                        fileInfoDto.setSave_folder(today);
                        fileInfoDto.setOriginal_file(originalFileName);
                        fileInfoDto.setSave_file(saveFileName);
                        //logger.debug("원본 파일 이름 : {}, 실제 저장 파일 이름 : {}", mfile.getOriginalFilename(), saveFileName);
                        mfile.transferTo(new File(folder, saveFileName)); //실제 파일을 해당 경로에 저장
                    }
                    fileInfos.add(fileInfoDto);
                }
                boardDto.setFileInfos(fileInfos);
            }
            boardService.writeArticle(boardDto);
            Map<String, String> json = new HashMap<>();
            json.put("msg", "글 등록 완료");
//            redirectAttributes.addAttribute("pgno", "1");
//            redirectAttributes.addAttribute("key", "");
//            redirectAttributes.addAttribute("word", "");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(json);
        }catch (Exception e){
            return exceptionHandling(e);
        }
    }

    //페이징 처리
    @ApiOperation(value = "게시판에 쓰여진 글들을 반환합니다", response = Map.class)
    @GetMapping("/list")
    public ResponseEntity<?> list(@RequestParam Map<String, String> map) {
        try {
            //logger.debug("list parameter pgno : {}", map.get("pgno"));
            List<Board> list = boardService.listArticle(map);
            Map<String, Object> json = new HashMap<>();
            json.put("articleList", list);
            Paging paging = boardService.getPagingInfo(map);
            json.put("pgInfo", paging);
            //PageNavigation pageNavigation = boardService.makePageNavigation(map);
//            mav.addObject("articles", list);
//            mav.addObject("navigation", pageNavigation);
//            mav.addObject("pgno", map.get("pgno"));
//            mav.addObject("key", map.get("key"));
//            mav.addObject("word", map.get("word"));
//            mav.setViewName("board/list");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(json);
        }catch (Exception e){
            return exceptionHandling(e);
        }
    }

    @ApiOperation(value = "상세 글 정보를 반환합니다.", response = Board.class)
    @GetMapping("/view/{articleNo}")
    public ResponseEntity<?> view(@PathVariable("articleNo") int articleNo) {
        //logger.debug("view articleNo : {}", articleNo);
        try {
            Board boardDto = boardService.getArticle(articleNo);
            boardService.updateHit(articleNo);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(boardDto);
        }catch (Exception e){
            return exceptionHandling(e);
        }
    }

    @ApiOperation(value = "글을 수정합니다.", response = Map.class)
    @PutMapping("/modify")
    public ResponseEntity<?> modify(@RequestBody Board boardDto) {
        //logger.debug("modify boardDto : {}", boardDto);
        try {
            boardService.modifyArticle(boardDto);
            Map<String, String> json = new HashMap<>();
            json.put("msg", "수정 완료");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(json);
        }catch (Exception e){
            return exceptionHandling(e);
        }
    }

    @ApiOperation(value = "선택된 글을 삭제합니다.", response = Map.class)
    @DeleteMapping("/delete/{articleNo}")
    public ResponseEntity<?> delete(@PathVariable("articleNo") int articleNo) {
        //logger.debug("delete articleNo : {}", articleNo);
//		boardService.deleteArticle(articleNo, servletContext.getRealPath(UPLOAD_PATH));
        try {
            boardService.deleteArticle(articleNo, uploadPath);
            Map<String, String> json = new HashMap<>();
            json.put("msg", "삭제 완료");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(json);
        }catch (Exception e){
            return exceptionHandling(e);
        }
    }

    private ResponseEntity<String> exceptionHandling(Exception e) {
        e.printStackTrace();
        return new ResponseEntity<String>("Error : " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
