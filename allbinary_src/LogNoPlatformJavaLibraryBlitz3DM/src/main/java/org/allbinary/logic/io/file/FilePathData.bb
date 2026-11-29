; jpackage org.allbinary.logic.io.file
; jclass FilePathData extends Object
; jfield FilePathData SEPARATORCHAR PATH_START
Global FilePathData__sinit% = 0
Global FilePathData__sv_instance% = 0
Function FilePathData__sget_instance%()
    FilePathData__clinit()
    Return FilePathData__sv_instance
    Return 0
End Function
Function FilePathData__sset_instance%(v%)
    FilePathData__clinit()
    FilePathData__sv_instance = v
    Return v
    Return 0
End Function
Function FilePathData__clinit%()
    If (FilePathData__sinit <> 0) Then
        Return 0
    EndIf
    FilePathData__sinit = 1
    Object__clinit()
    FilePathData__sv_instance = FilePathData__new_0()
    Return 0
    Return 0
End Function
Function FilePathData__initFields%(this%)
    FilePathData__uset_SEPARATORCHAR(this, File__sget_separatorChar())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FilePathData__uset_PATH_START(this, File__sget_separator())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FilePathData__s_getInstance_0%()
    FilePathData__clinit()
    Return FilePathData__sget_instance()
    Return 0
    Return 0
End Function
Function FilePathData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FilePathData__initFields(this)
    If (File__sget_separatorChar() = 92) Then
        FilePathData__uset_PATH_START(this, jr_concat(File__sget_separator(), File__sget_separator()))
    EndIf
    Return 0
    Return 0
End Function
Function FilePathData__new_0%()
    Local this%
    FilePathData__clinit()
    this = jnew(jcid_FilePathData, jsize_FilePathData)
    FilePathData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

