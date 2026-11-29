; jpackage org.allbinary.logic.io.file
; jclass FileUnamedUtil extends Object
; jfield FileUnamedUtil commonSeps
Global FileUnamedUtil__sinit% = 0
Global FileUnamedUtil__sv_instance% = 0
Function FileUnamedUtil__sget_instance%()
    FileUnamedUtil__clinit()
    Return FileUnamedUtil__sv_instance
    Return 0
End Function
Function FileUnamedUtil__sset_instance%(v%)
    FileUnamedUtil__clinit()
    FileUnamedUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FileUnamedUtil__clinit%()
    If (FileUnamedUtil__sinit <> 0) Then
        Return 0
    EndIf
    FileUnamedUtil__sinit = 1
    Object__clinit()
    FileUnamedUtil__sv_instance = FileUnamedUtil__new_0()
    Return 0
    Return 0
End Function
Function FileUnamedUtil__initFields%(this%)
    FileUnamedUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUnamedUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FileUnamedUtil__initFields(this)
    Return 0
End Function
Function FileUnamedUtil__new_0%()
    Local this%
    FileUnamedUtil__clinit()
    this = jnew(jcid_FileUnamedUtil, jsize_FileUnamedUtil)
    FileUnamedUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileUnamedUtil__s_getInstance_0%()
    FileUnamedUtil__clinit()
    Return FileUnamedUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FileUnamedUtil__m_process_1__pS%(this%, p_string%)
    Local l_string%, l_simplifiedString%
    l_string = p_string
    l_simplifiedString = jm_toLowerCase_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_simplifiedString = jm_replace_2__hSS(l_simplifiedString, jgetf_SPACE(FileUnamedUtil__uget_commonSeps(this)), jgetf_UNDERSCORE(FileUnamedUtil__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_simplifiedString = jm_replace_2__hSS(l_simplifiedString, jgetf_DASH(FileUnamedUtil__uget_commonSeps(this)), jgetf_UNDERSCORE(FileUnamedUtil__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_simplifiedString
    Return 0
    Return 0
End Function

