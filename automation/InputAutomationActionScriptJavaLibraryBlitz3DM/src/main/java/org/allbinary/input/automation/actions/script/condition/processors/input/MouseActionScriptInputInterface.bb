; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jinterface MouseActionScriptInputInterface extends ProfileActionScriptInputInterface
; jabstract MouseActionScriptInputInterface setPoint_1
; jabstract MouseActionScriptInputInterface getPoint_0
; jabstract MouseActionScriptInputInterface getButtonClicks_0
; jabstract MouseActionScriptInputInterface setButtonClicks_1
; jabstract MouseActionScriptInputInterface log_0
Global MouseActionScriptInputInterface__sinit% = 0
Function MouseActionScriptInputInterface__clinit%()
    If (MouseActionScriptInputInterface__sinit <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputInterface__sinit = 1
    Return 0
    Return 0
End Function

