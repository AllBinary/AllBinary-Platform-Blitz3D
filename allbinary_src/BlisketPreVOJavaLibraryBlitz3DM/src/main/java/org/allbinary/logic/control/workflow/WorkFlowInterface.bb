; jpackage org.allbinary.logic.control.workflow
; jinterface WorkFlowInterface
; jabstract WorkFlowInterface getName_0
; jabstract WorkFlowInterface process_0
Global WorkFlowInterface__sinit% = 0
Function WorkFlowInterface__clinit%()
    If (WorkFlowInterface__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowInterface__sinit = 1
    Return 0
    Return 0
End Function

