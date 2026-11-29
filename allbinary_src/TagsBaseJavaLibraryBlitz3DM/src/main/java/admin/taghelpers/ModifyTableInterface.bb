; jpackage admin.taghelpers
; jinterface ModifyTableInterface
; jabstract ModifyTableInterface insert_0
; jabstract ModifyTableInterface delete_0
; jabstract ModifyTableInterface update_0
Global ModifyTableInterface__sinit% = 0
Function ModifyTableInterface__clinit%()
    If (ModifyTableInterface__sinit <> 0) Then
        Return 0
    EndIf
    ModifyTableInterface__sinit = 1
    Return 0
    Return 0
End Function

