; jpackage org.allbinary.graphics.displayable
; jinterface DisplayableInterface
; jabstract DisplayableInterface addCommand_1
; jabstract DisplayableInterface getHeight_0
; jabstract DisplayableInterface getWidth_0
; jabstract DisplayableInterface removeCommand_1
; jabstract DisplayableInterface setCommandListener_1
Global DisplayableInterface__sinit% = 0
Function DisplayableInterface__clinit%()
    If (DisplayableInterface__sinit <> 0) Then
        Return 0
    EndIf
    DisplayableInterface__sinit = 1
    Return 0
    Return 0
End Function

