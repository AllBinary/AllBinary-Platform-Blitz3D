; jpackage org.allbinary.input.motion.button
; jclass BasicTouchButtonsBuilder extends BaseTouchInput
; jfield BasicTouchButtonsBuilder logUtil
Global BasicTouchButtonsBuilder__sinit% = 0
Global BasicTouchButtonsBuilder__sv_SINGLETON% = 0
Function BasicTouchButtonsBuilder__sget_SINGLETON%()
    BasicTouchButtonsBuilder__clinit()
    Return BasicTouchButtonsBuilder__sv_SINGLETON
    Return 0
End Function
Function BasicTouchButtonsBuilder__sset_SINGLETON%(v%)
    BasicTouchButtonsBuilder__clinit()
    BasicTouchButtonsBuilder__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function BasicTouchButtonsBuilder__clinit%()
    If (BasicTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
    BasicTouchButtonsBuilder__sv_SINGLETON = BasicTouchButtonsBuilder__new_0()
    Return 0
    Return 0
End Function
Function BasicTouchButtonsBuilder__initFields%(this%)
    BasicTouchButtonsBuilder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchButtonsBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicTouchButtonsBuilder__initFields(this)
    Return 0
End Function
Function BasicTouchButtonsBuilder__new_0%()
    Local this%
    BasicTouchButtonsBuilder__clinit()
    this = jnew(jcid_BasicTouchButtonsBuilder, jsize_BasicTouchButtonsBuilder)
    BasicTouchButtonsBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTouchButtonsBuilder__s_getInstance_0%()
    BasicTouchButtonsBuilder__clinit()
    Return BasicTouchButtonsBuilder__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function BasicTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BasicTouchButtonsBuilder__uget_logUtil(this), jgetf_START(BasicTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_GET_LIST(BasicTouchButtonsBuilder__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_list
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(BasicTouchButtonsBuilder__uget_logUtil(this), jgetf_EXCEPTION(BasicTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_GET_LIST(BasicTouchButtonsBuilder__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

