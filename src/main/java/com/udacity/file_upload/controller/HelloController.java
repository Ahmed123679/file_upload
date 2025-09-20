package com.udacity.file_upload.controller;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HelloController {
    
    Map<String,Object> result = new HashMap<>();
    private static final String UPLOAD_PATH="D:/IBM Java/uploads/";


    @GetMapping("/")
    public String uploadHome() {
        return "upload";
    }
    @PostMapping("/upload")
    public String singleFileUpload(@RequestParam("file")MultipartFile file, RedirectAttributes redirectAttributes)
    {
        if(file.isEmpty())
        {
            redirectAttributes.addFlashAttribute("message","Please Select a file");
                return "redirect:/";
        }
        try {
            file.transferTo(new File(UPLOAD_PATH+file.getOriginalFilename()));
           redirectAttributes.addFlashAttribute("message","your file: "+ file.getOriginalFilename() + " has been uploaded successfuly");
            return "redirect:/uploadStatus";
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("message","Error uploading file: " + e.getMessage());
            return "redirect:/";
        }



    }
    private static void writeFile(MultipartFile file) throws IOException {

            file.transferTo(new File(UPLOAD_PATH+file.getOriginalFilename()));


    }
    @PostMapping("/uploadMultiple")
    public String multiFileUpload(@RequestParam("file")MultipartFile[] file, RedirectAttributes redirectAttributes)
    {
        List<MultipartFile> files = List.of(file);
        if(files.isEmpty())
        {
            redirectAttributes.addFlashAttribute("message","Please Select a file");
                return "redirect:/";
        }
        try {
            StringBuffer message = new StringBuffer();
            files.forEach(f-> {
                try {
                     writeFile(f);

                     message.append("your file: ").append(f.getOriginalFilename()).append(" has been uploaded successfuly\n");


                } catch (IOException e) {
                    throw new RuntimeException(e);
                }finally {
                    redirectAttributes.addFlashAttribute("message",message.toString());

                }
            });
            return "redirect:/uploadStatus";

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("message","Error uploading file: " + e.getMessage());
            return "redirect:/";
        }



    }
    @GetMapping("/uploadStatus")
    public String uploadStatus() {
        return "uploadStatus";
    }
}
