; jpackage org.allbinary.data.tables.workflow
; jinterface WorkFlowEntityInterface extends BasicDataTableInterface
; jabstract WorkFlowEntityInterface get_1
; jabstract WorkFlowEntityInterface get_2
; jabstract WorkFlowEntityInterface delete_2
; jabstract WorkFlowEntityInterface insert_1
; jabstract WorkFlowEntityInterface update_1
Global WorkFlowEntityInterface__sinit% = 0
Function WorkFlowEntityInterface__clinit%()
    If (WorkFlowEntityInterface__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowEntityInterface__sinit = 1
    Return 0
    Return 0
End Function

