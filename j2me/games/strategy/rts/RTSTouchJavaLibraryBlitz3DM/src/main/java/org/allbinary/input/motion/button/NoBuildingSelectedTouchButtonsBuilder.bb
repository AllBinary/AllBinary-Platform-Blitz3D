; jpackage org.allbinary.input.motion.button
; jclass NoBuildingSelectedTouchButtonsBuilder extends BaseTouchInput
; jfield NoBuildingSelectedTouchButtonsBuilder logUtil
Global NoBuildingSelectedTouchButtonsBuilder__sinit% = 0
Function NoBuildingSelectedTouchButtonsBuilder__clinit%()
    If (NoBuildingSelectedTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    NoBuildingSelectedTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
    Return 0
    Return 0
End Function
Function NoBuildingSelectedTouchButtonsBuilder__initFields%(this%)
    NoBuildingSelectedTouchButtonsBuilder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoBuildingSelectedTouchButtonsBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoBuildingSelectedTouchButtonsBuilder__initFields(this)
    Return 0
End Function
Function NoBuildingSelectedTouchButtonsBuilder__new_0%()
    Local this%
    NoBuildingSelectedTouchButtonsBuilder__clinit()
    this = jnew(jcid_NoBuildingSelectedTouchButtonsBuilder, jsize_NoBuildingSelectedTouchButtonsBuilder)
    NoBuildingSelectedTouchButtonsBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoBuildingSelectedTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(NoBuildingSelectedTouchButtonsBuilder__uget_logUtil(this), jgetf_START(NoBuildingSelectedTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(NoBuildingSelectedTouchButtonsBuilder__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(NoBuildingSelectedTouchButtonsBuilder__uget_logUtil(this), jgetf_EXCEPTION(NoBuildingSelectedTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(NoBuildingSelectedTouchButtonsBuilder__uget_commonStrings(this)), l_e)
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

