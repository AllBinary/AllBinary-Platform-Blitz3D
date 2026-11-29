; jpackage admin.taghelpers
; jinterface BasicTableInterface
; jabstract BasicTableInterface drop_0
; jabstract BasicTableInterface create_0
; jabstract BasicTableInterface restore_0
; jabstract BasicTableInterface backup_0
Global BasicTableInterface__sinit% = 0
Function BasicTableInterface__clinit%()
    If (BasicTableInterface__sinit <> 0) Then
        Return 0
    EndIf
    BasicTableInterface__sinit = 1
    Return 0
    Return 0
End Function

