; jpackage admin.taghelpers
; jinterface TableInterface extends BasicTableInterface ModifyTableInterface
Global TableInterface__sinit% = 0
Function TableInterface__clinit%()
    If (TableInterface__sinit <> 0) Then
        Return 0
    EndIf
    TableInterface__sinit = 1
    Return 0
    Return 0
End Function

