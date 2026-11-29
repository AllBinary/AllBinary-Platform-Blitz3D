; jpackage org.allbinary.logic.communication.log
; jclass TestRemoteLogUtil extends Object
Global TestRemoteLogUtil__sinit% = 0
Global TestRemoteLogUtil__sv_PATH% = 0
Function TestRemoteLogUtil__sget_PATH%()
    TestRemoteLogUtil__clinit()
    Return TestRemoteLogUtil__sv_PATH
    Return 0
End Function
Function TestRemoteLogUtil__sset_PATH%(v%)
    TestRemoteLogUtil__clinit()
    TestRemoteLogUtil__sv_PATH = v
    Return v
    Return 0
End Function
Function TestRemoteLogUtil__clinit%()
    If (TestRemoteLogUtil__sinit <> 0) Then
        Return 0
    EndIf
    TestRemoteLogUtil__sinit = 1
    Object__clinit()
    TestRemoteLogUtil__sv_PATH = jr_str(jls_e606319630d8e53b)
    Return 0
    Return 0
End Function
Function TestRemoteLogUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestRemoteLogUtil__init_0%(this%)
    Local l_logUtil%, l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestRemoteLogUtil__initFields(this)
    jm_init_2__hUS(Globals__s_getInstance_0(), jm_getClassLoader_0(jr_classNameOf(this)), TestRemoteLogUtil__sget_PATH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_4__hSSSO(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_0cbc6611f5540bd0), jr_str(jls_3b5abaddc0344111), Exception__new_1(jr_str(jls_354bd603234dc3fb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestRemoteLogUtil__new_0%()
    Local this%
    TestRemoteLogUtil__clinit()
    this = jnew(jcid_TestRemoteLogUtil, jsize_TestRemoteLogUtil)
    TestRemoteLogUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestRemoteLogUtil__s_main_1__pA%(p_args%)
    Local l_args%
    TestRemoteLogUtil__clinit()
    l_args = p_args
    TestRemoteLogUtil__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0cbc6611f5540bd0 "Test"
; jstr jls_354bd603234dc3fb "Pretend Exception"
; jstr jls_3b5abaddc0344111 "TestClass"
; jstr jls_e606319630d8e53b "G:\mnt\bc\mydev\work\allbinary_src\licensing\data\"

