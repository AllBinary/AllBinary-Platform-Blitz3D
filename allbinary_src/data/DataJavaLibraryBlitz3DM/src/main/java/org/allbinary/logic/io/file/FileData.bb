; jpackage org.allbinary.logic.io.file
; jclass FileData extends Object
; jfield FileData NAME ISFILE ISDIRECTORY ISHIDDEN ISABSOLUTE ROOT_NAME PATH ABSOLUTE_PATH CANONICAL_PATH PARENT MINLEN MAXLEN MAXIMAGEFILESIZE MINIMAGEFILESIZE MAXDOWNLOADABLEFILESIZE MINDOWNLOADABLEFILESIZE
Global FileData__sinit% = 0
Global FileData__sv_instance% = 0
Function FileData__sget_instance%()
    FileData__clinit()
    Return FileData__sv_instance
    Return 0
End Function
Function FileData__sset_instance%(v%)
    FileData__clinit()
    FileData__sv_instance = v
    Return v
    Return 0
End Function
Function FileData__clinit%()
    If (FileData__sinit <> 0) Then
        Return 0
    EndIf
    FileData__sinit = 1
    Object__clinit()
    FileData__sv_instance = FileData__new_0()
    Return 0
    Return 0
End Function
Function FileData__initFields%(this%)
    FileData__uset_NAME(this, jr_str(jls_4fa9034e961c8e7e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_ISFILE(this, jr_str(jls_ddda782693251416))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_ISDIRECTORY(this, jr_str(jls_13ded962991d42c9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_ISHIDDEN(this, jr_str(jls_6004a5ab6b73c167))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_ISABSOLUTE(this, jr_str(jls_faf13473df727407))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_ROOT_NAME(this, jr_str(jls_13d1f5c221cb2253))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_PATH(this, jr_str(jls_c66b718fccde8692))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_ABSOLUTE_PATH(this, jr_str(jls_1d7f38df8e58ab1e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_CANONICAL_PATH(this, jr_str(jls_228ff394c0c8d85c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_PARENT(this, jr_str(jls_725496bf1834c4a3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_MINLEN(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_MAXLEN(this, 120)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_MAXIMAGEFILESIZE(this, 1048576)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_MINIMAGEFILESIZE(this, 32)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_MAXDOWNLOADABLEFILESIZE(this, (1048576 * 20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__uset_MINDOWNLOADABLEFILESIZE(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileData__s_getInstance_0%()
    FileData__clinit()
    Return FileData__sget_instance()
    Return 0
    Return 0
End Function
Function FileData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileData__initFields(this)
    Return 0
    Return 0
End Function
Function FileData__new_0%()
    Local this%
    FileData__clinit()
    this = jnew(jcid_FileData, jsize_FileData)
    FileData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_13d1f5c221cb2253 "FILE_ROOT_NAME"
; jstr jls_13ded962991d42c9 "FILE_ISDIRECTORY"
; jstr jls_1d7f38df8e58ab1e "FILE_ABSOLUTE_PATH"
; jstr jls_228ff394c0c8d85c "FILE_CANONICAL_PATH"
; jstr jls_4fa9034e961c8e7e "FILE_NAME"
; jstr jls_6004a5ab6b73c167 "FILE_ISHIDDEN"
; jstr jls_725496bf1834c4a3 "FILE_PARENT"
; jstr jls_c66b718fccde8692 "FILE_PATH"
; jstr jls_ddda782693251416 "FILE_ISFILE"
; jstr jls_faf13473df727407 "FILE_ISABSOLUTE"

