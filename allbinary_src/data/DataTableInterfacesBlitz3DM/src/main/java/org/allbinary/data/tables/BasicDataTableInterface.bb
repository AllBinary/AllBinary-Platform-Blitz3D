; jpackage org.allbinary.data.tables
; jinterface BasicDataTableInterface
; jabstract BasicDataTableInterface createTable_0
; jabstract BasicDataTableInterface dropTable_0
Global BasicDataTableInterface__sinit% = 0
Function BasicDataTableInterface__clinit%()
    If (BasicDataTableInterface__sinit <> 0) Then
        Return 0
    EndIf
    BasicDataTableInterface__sinit = 1
    Return 0
    Return 0
End Function

