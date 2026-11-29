; jpackage org.allbinary.data.tables.staticpages
; jinterface StaticPagesEntityInterface extends BasicDataTableInterface
; jabstract StaticPagesEntityInterface getFile_2
; jabstract StaticPagesEntityInterface delete_1
; jabstract StaticPagesEntityInterface insert_1
; jabstract StaticPagesEntityInterface update_1
Global StaticPagesEntityInterface__sinit% = 0
Function StaticPagesEntityInterface__clinit%()
    If (StaticPagesEntityInterface__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesEntityInterface__sinit = 1
    Return 0
    Return 0
End Function

