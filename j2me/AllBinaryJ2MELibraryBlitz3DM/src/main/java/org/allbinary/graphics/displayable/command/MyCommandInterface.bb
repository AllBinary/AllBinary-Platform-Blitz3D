; jpackage org.allbinary.graphics.displayable.command
; jinterface MyCommandInterface
; jabstract MyCommandInterface addCommand_1
; jabstract MyCommandInterface removeAllCommands_0
Global MyCommandInterface__sinit% = 0
Function MyCommandInterface__clinit%()
    If (MyCommandInterface__sinit <> 0) Then
        Return 0
    EndIf
    MyCommandInterface__sinit = 1
    Return 0
    Return 0
End Function

