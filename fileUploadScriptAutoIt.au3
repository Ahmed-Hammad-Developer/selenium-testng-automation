; ==============================================================================
; AutoIt Script: Select and Open a File in the Windows "Open" Dialog
;
; Detected Window Info from screenshot:
;   - Window Title : "Open" (Class: #32770)
;   - File name box: Class = "Edit", Instance = "1"  -> Control ID: "Edit1"
;   - Open button  : Typically "Button1" (verify with Finder Tool if needed)
;
; Note: The dialog filter in the screenshot is set to "Custom Files (*.webp;...)".
; Make sure the file extension you pass matches an allowed type in the filter
; (for example, a .webp file), or switch the filter/type a matching path.
; ==============================================================================

; 1. Shift focus to the file upload / open window
; Waits up to 10 seconds for the active window titled "Open", then focuses
; the "File name" edit box control ("Edit1").
WinWaitActive("Open", "", 10)
ControlFocus("Open", "", "Edit1")

; 2. Set text/path into the file name edit box
; Inserts the full file path directly into "Edit1".
ControlSetText("Open", "", "Edit1", "C:\Users\ahmed\Downloads\Ahmed_Khaled_Hammad_Quality_Engineer.pdf")

; 3. Click "Open" to confirm and upload/select the file
; Clicks the "Open" button control ("Button1").
ControlClick("Open", "", "Button1")
