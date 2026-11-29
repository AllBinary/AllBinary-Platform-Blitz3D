; jpackage org.allbinary.input.automation
; jclass ImageOutputData extends Object
Global ImageOutputData__sinit% = 0
Global ImageOutputData__sv_SAVE_PATH% = 0
Function ImageOutputData__sget_SAVE_PATH%()
    ImageOutputData__clinit()
    Return ImageOutputData__sv_SAVE_PATH
    Return 0
End Function
Function ImageOutputData__sset_SAVE_PATH%(v%)
    ImageOutputData__clinit()
    ImageOutputData__sv_SAVE_PATH = v
    Return v
    Return 0
End Function
Function ImageOutputData__clinit%()
    If (ImageOutputData__sinit <> 0) Then
        Return 0
    EndIf
    ImageOutputData__sinit = 1
    Object__clinit()
    ImageOutputData__sv_SAVE_PATH = jm_toString_0(jm_appendchar_1__hC(jm_append_1__hS(jm_appendchar_1__hC(jm_append_1__hS(StringMaker__new_0(), System__s_getProperty_1__hS(jr_str(jls_7048547f254b8054))), jgetf_SEPARATORCHAR(FilePathData__s_getInstance_0())), jr_str(jls_c030b16ec75c569b)), jgetf_SEPARATORCHAR(FilePathData__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function ImageOutputData__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageOutputData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageOutputData__initFields(this)
    Return 0
    Return 0
End Function
Function ImageOutputData__new_0%()
    Local this%
    ImageOutputData__clinit()
    this = jnew(jcid_ImageOutputData, jsize_ImageOutputData)
    ImageOutputData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_7048547f254b8054 "user.dir"
; jstr jls_c030b16ec75c569b "saves"

