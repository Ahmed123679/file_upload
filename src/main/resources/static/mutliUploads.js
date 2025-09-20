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

