; jpackage org.allbinary.globals
; jclass PATH_GLOBALS extends Object
; jfield PATH_GLOBALS DATA_PATH INIT_PATH VIEWS_PATH LOG_PATH BACKUP_PATH
Global PATH_GLOBALS__sinit% = 0
Global PATH_GLOBALS__sv_instance% = 0
Function PATH_GLOBALS__sget_instance%()
    PATH_GLOBALS__clinit()
    Return PATH_GLOBALS__sv_instance
    Return 0
End Function
Function PATH_GLOBALS__sset_instance%(v%)
    PATH_GLOBALS__clinit()
    PATH_GLOBALS__sv_instance = v
    Return v
    Return 0
End Function
Function PATH_GLOBALS__clinit%()
    If (PATH_GLOBALS__sinit <> 0) Then
        Return 0
    EndIf
    PATH_GLOBALS__sinit = 1
    Object__clinit()
    PATH_GLOBALS__sv_instance = PATH_GLOBALS__new_0()
    Return 0
    Return 0
End Function
Function PATH_GLOBALS__initFields%(this%)
    Return 0
    Return 0
End Function
Function PATH_GLOBALS__s_getInstance_0%()
    PATH_GLOBALS__clinit()
    Return PATH_GLOBALS__sget_instance()
    Return 0
    Return 0
End Function
Function PATH_GLOBALS__init_0%(this%)
    Local l_stringBuffer%, l_abPathData%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PATH_GLOBALS__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abPathData = AbPathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8d777f385d3dfec8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(l_abPathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PATH_GLOBALS__uset_DATA_PATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PATH_GLOBALS__uget_DATA_PATH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INIT(CommonStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(l_abPathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PATH_GLOBALS__uset_INIT_PATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PATH_GLOBALS__uget_DATA_PATH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_dc1d71bbb5c4d2a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(l_abPathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PATH_GLOBALS__uset_LOG_PATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PATH_GLOBALS__uget_DATA_PATH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_402051f4be0cc3aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(l_abPathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PATH_GLOBALS__uset_BACKUP_PATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PATH_GLOBALS__uget_INIT_PATH(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_59a14a5786fe7a10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(l_abPathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PATH_GLOBALS__uset_VIEWS_PATH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PATH_GLOBALS__new_0%()
    Local this%
    PATH_GLOBALS__clinit()
    this = jnew(jcid_PATH_GLOBALS, jsize_PATH_GLOBALS)
    PATH_GLOBALS__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_402051f4be0cc3aa "backup"
; jstr jls_59a14a5786fe7a10 "views"
; jstr jls_8d777f385d3dfec8 "data"
; jstr jls_dc1d71bbb5c4d2a5 "log"

