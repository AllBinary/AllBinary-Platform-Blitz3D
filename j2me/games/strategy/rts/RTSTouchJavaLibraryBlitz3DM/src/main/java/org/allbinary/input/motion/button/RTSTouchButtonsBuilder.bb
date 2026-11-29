; jpackage org.allbinary.input.motion.button
; jclass RTSTouchButtonsBuilder extends BaseTouchInput
; jfield RTSTouchButtonsBuilder logUtil
Global RTSTouchButtonsBuilder__sinit% = 0
Function RTSTouchButtonsBuilder__clinit%()
    If (RTSTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    RTSTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
    Return 0
    Return 0
End Function
Function RTSTouchButtonsBuilder__initFields%(this%)
    RTSTouchButtonsBuilder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSTouchButtonsBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSTouchButtonsBuilder__initFields(this)
    Return 0
End Function
Function RTSTouchButtonsBuilder__new_0%()
    Local this%
    RTSTouchButtonsBuilder__clinit()
    this = jnew(jcid_RTSTouchButtonsBuilder, jsize_RTSTouchButtonsBuilder)
    RTSTouchButtonsBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(RTSTouchButtonsBuilder__uget_logUtil(this), jgetf_START(RTSTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(RTSTouchButtonsBuilder__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hU(l_list, jm_getList_0(BasicTouchButtonsBuilder__new_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hU(l_list, jm_getList_0(BuildingScrollTouchButtonsBuilder__new_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hU(l_list, jm_getList_0(UpgradeDowngradeTouchButtonsBuilder__new_0()))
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
        jm_put_4__hSOSU(RTSTouchButtonsBuilder__uget_logUtil(this), jgetf_EXCEPTION(RTSTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(RTSTouchButtonsBuilder__uget_commonStrings(this)), l_e)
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

