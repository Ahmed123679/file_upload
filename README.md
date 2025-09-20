# File Upload app using Spring boot framework

## Main class 
```java

public class FileUploadApplication {

	public static void main(String[] args) {
		SpringApplication.run(FileUploadApplication.class, args);
	}
	

}

```
---
## Controller Class

- request Url for uploading file has a `MutipartFile` object  to handle the uploaded files
- form field holding files named `file`
- there is two endpoints one for multiple file and another for single

```java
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

```
---
## Html Page Front-end

- to upload a file using form :
    - method must be `post`
    - encoding type must be `multipart/form-data` to enable file uploading

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>File Upload</title>
</head>
<body>
<h2>Upload a File</h2>
<form id = "uploadForm" method="POST" enctype="multipart/form-data" action="/upload">
    <input type="file" name="file" id="fileInput"/>
    <button type="submit">Upload</button>
    
    <br>
    <input type="checkbox" id="multi" onclick="toggleMultiUpload()">
    <label for="multi">do you want to upload mutiple files</label>
</form>
<p th:text="${message}"></p>

<script th:src="@{/mutliUploads.js}"></script>
</body>
</html>

```

```js
function toggleMultiUpload() {
    console.log("check box is toggled")
            const checkbox = document.getElementById("multi");
            const fileInput = document.getElementById("fileInput");
            const form = document.getElementById("uploadForm");

            if (checkbox.checked) {
                fileInput.setAttribute("multiple", "multiple");   // enable multiple files
                form.action = "/uploadMultiple";                  // change action URL
            } else {
                fileInput.removeAttribute("multiple");            // single file only
                form.action = "/upload";                          // default single upload
            }
        }


```


