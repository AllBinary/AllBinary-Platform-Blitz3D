; jpackage org.allbinary.input.motion.button
; jclass BasicTouchButtonsBuilder extends BaseTouchInput
; jfield BasicTouchButtonsBuilder logUtil
Global BasicTouchButtonsBuilder__sinit% = 0
Function BasicTouchButtonsBuilder__clinit%()
    If (BasicTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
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
Function BasicTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, l_commonButtons%, l_touchButtonLocationHelper%, l_basicTouchButtonCellPositionFactory%
    Local l_UP%, l_DOWN%, l_LEFT%, l_RIGHT%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BasicTouchButtonsBuilder__uget_logUtil(this), jgetf_START(BasicTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(BasicTouchButtonsBuilder__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_commonButtons = CommonButtons__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_touchButtonLocationHelper = TouchButtonLocationHelper__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicTouchButtonCellPositionFactory = BasicTouchButtonCellPositionFactory__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_UP = TouchButton__s_createButton_6__hUUUUII(jgetf_UP(BasicTouchInputFactory__s_getInstance_0()), TouchButtonUpResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_SECOND_FROM_BOTTOM_LEFT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_DOWN = TouchButton__s_createButton_6__hUUUUII(jgetf_DOWN(BasicTouchInputFactory__s_getInstance_0()), TouchButtonDownResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_BOTTOM_LEFT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_LEFT = TouchButton__s_createButton_6__hUUUUII(jgetf_SPECIAL_BUTTON_FOUR(BasicTouchInputFactory__s_getInstance_0()), TouchButtonTurnLeftResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_BOTTOM_SECOND_FROM_RIGHT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_RIGHT = TouchButton__s_createButton_6__hUUUUII(jgetf_SPECIAL_BUTTON_THREE(BasicTouchInputFactory__s_getInstance_0()), TouchButtonTurnRightResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_BOTTOM_RIGHT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xTouchButton(l_list, l_UP)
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
        jm_add_1__hO__xTouchButton(l_list, l_DOWN)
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

