; jpackage org.allbinary.input.motion.button
; jclass PreGameScrollSelectionTouchButtonsBuilder extends BaseTouchInput
; jfield PreGameScrollSelectionTouchButtonsBuilder logUtil
Global PreGameScrollSelectionTouchButtonsBuilder__sinit% = 0
Function PreGameScrollSelectionTouchButtonsBuilder__clinit%()
    If (PreGameScrollSelectionTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    PreGameScrollSelectionTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
    Return 0
    Return 0
End Function
Function PreGameScrollSelectionTouchButtonsBuilder__initFields%(this%)
    PreGameScrollSelectionTouchButtonsBuilder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreGameScrollSelectionTouchButtonsBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PreGameScrollSelectionTouchButtonsBuilder__initFields(this)
    Return 0
End Function
Function PreGameScrollSelectionTouchButtonsBuilder__new_0%()
    Local this%
    PreGameScrollSelectionTouchButtonsBuilder__clinit()
    this = jnew(jcid_PreGameScrollSelectionTouchButtonsBuilder, jsize_PreGameScrollSelectionTouchButtonsBuilder)
    PreGameScrollSelectionTouchButtonsBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreGameScrollSelectionTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, l_touchButtonLocationHelper%, l_commonButtons%, l_basicTouchButtonCellPositionFactory%
    Local l_LEFT%, l_RIGHT%, l_START%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(PreGameScrollSelectionTouchButtonsBuilder__uget_logUtil(this), jgetf_START(PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_GET_LIST(PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_touchButtonLocationHelper = TouchButtonLocationHelper__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_commonButtons = CommonButtons__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicTouchButtonCellPositionFactory = BasicTouchButtonCellPositionFactory__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_LEFT = TouchButton__s_createButton_6__hUUUUII(jgetf_LEFT(BasicTouchInputFactory__s_getInstance_0()), TouchButtonStrafeLeftResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_TOP_LEFT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_RIGHT = TouchButton__s_createButton_6__hUUUUII(jgetf_RIGHT(BasicTouchInputFactory__s_getInstance_0()), TouchButtonStrafeRightResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_TOP_RIGHT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_START = TouchButton__s_createButton_6__hUUUUII(jgetf_SPECIAL_BUTTON_FIVE(BasicTouchInputFactory__s_getInstance_0()), TouchButtonStartResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_BOTTOM_RIGHT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xTouchButton(l_list, l_LEFT)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xTouchButton(l_list, l_RIGHT)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xTouchButton(l_list, l_START)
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
        jm_put_4__hSOSU(PreGameScrollSelectionTouchButtonsBuilder__uget_logUtil(this), jgetf_EXCEPTION(PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_GET_LIST(PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings(this)), l_e)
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

