; jpackage org.allbinary.logic.io.path
; jclass AbFilePath extends AbPath
Global AbFilePath__sinit% = 0
Function AbFilePath__clinit%()
    If (AbFilePath__sinit <> 0) Then
        Return 0
    EndIf
    AbFilePath__sinit = 1
    AbPath__clinit()
    Return 0
    Return 0
End Function
Function AbFilePath__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFilePath__init_1%(this%, p_aPath%)
    Local l_aPath%, l_pathData%, l_abPathUtil%
    l_aPath = p_aPath
    AbPath__init_2(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFilePath__initFields(this)
    l_pathData = AbPathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abPathUtil = PathUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFilePath__uset_schema(this, jm_getSchema_1__hS(this, l_aPath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(this, jm_getNameFromPath_1__hS(l_pathData, l_aPath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPath_1__hS(this, jm_adjust_1__hU(l_abPathUtil, jm_getPathFromPath_1__hS(this, jm_toString_0(jm_removeNameFromPath_1__hS(l_abPathUtil, l_aPath)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFilePath__new_1%(p_aPath%)
    Local this%
    AbFilePath__clinit()
    this = jnew(jcid_AbFilePath, jsize_AbFilePath)
    AbFilePath__init_1(this, p_aPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

