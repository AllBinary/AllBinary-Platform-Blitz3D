; jpackage org.allbinary.gui.dialog
; jinterface FileJDialogListenerInterface
; jabstract FileJDialogListenerInterface onFiles_1
Global FileJDialogListenerInterface__sinit% = 0
Function FileJDialogListenerInterface__clinit%()
    If (FileJDialogListenerInterface__sinit <> 0) Then
        Return 0
    EndIf
    FileJDialogListenerInterface__sinit = 1
    Return 0
    Return 0
End Function

