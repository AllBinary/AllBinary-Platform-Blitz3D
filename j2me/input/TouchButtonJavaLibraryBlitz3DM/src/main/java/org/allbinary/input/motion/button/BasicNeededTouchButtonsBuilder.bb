; jpackage org.allbinary.input.motion.button
; jclass BasicNeededTouchButtonsBuilder extends BaseTouchInput
; jfield BasicNeededTouchButtonsBuilder logUtil
Global BasicNeededTouchButtonsBuilder__sinit% = 0
Function BasicNeededTouchButtonsBuilder__clinit%()
    If (BasicNeededTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    BasicNeededTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
    Return 0
    Return 0
End Function
Function BasicNeededTouchButtonsBuilder__initFields%(this%)
    BasicNeededTouchButtonsBuilder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicNeededTouchButtonsBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicNeededTouchButtonsBuilder__initFields(this)
    Return 0
End Function
Function BasicNeededTouchButtonsBuilder__new_0%()
    Local this%
    BasicNeededTouchButtonsBuilder__clinit()
    this = jnew(jcid_BasicNeededTouchButtonsBuilder, jsize_BasicNeededTouchButtonsBuilder)
    BasicNeededTouchButtonsBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicNeededTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, l_touchButtonLocationHelper%, l_basicTouchButtonCellPositionFactory%, l_commonButtons%
    Local l_animationInterface%, l_UP%, l_DOWN%, l_LEFT%, l_RIGHT%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BasicNeededTouchButtonsBuilder__uget_logUtil(this), jgetf_START(BasicNeededTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(BasicNeededTouchButtonsBuilder__uget_commonStrings(this)))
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
        l_basicTouchButtonCellPositionFactory = BasicTouchButtonCellPositionFactory__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_commonButtons = CommonButtons__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_animationInterface = jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_UP = TouchButton__new_7(jgetf_UP(BasicTouchInputFactory__s_getInstance_0()), l_animationInterface, l_animationInterface, jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_SECOND_FROM_BOTTOM_LEFT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_DOWN = TouchButton__new_7(jgetf_DOWN(BasicTouchInputFactory__s_getInstance_0()), l_animationInterface, l_animationInterface, jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_BOTTOM_LEFT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_LEFT = TouchButton__new_7(jgetf_LEFT(BasicTouchInputFactory__s_getInstance_0()), l_animationInterface, l_animationInterface, jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_BOTTOM_SECOND_FROM_RIGHT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_RIGHT = TouchButton__new_7(jgetf_RIGHT(BasicTouchInputFactory__s_getInstance_0()), l_animationInterface, l_animationInterface, jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_BOTTOM_RIGHT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xTouchButton(l_list, l_UP)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xTouchButton(l_list, l_DOWN)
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
        jm_put_4__hSOSU(BasicNeededTouchButtonsBuilder__uget_logUtil(this), jgetf_EXCEPTION(BasicNeededTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_GET_LIST(BasicNeededTouchButtonsBuilder__uget_commonStrings(this)), l_e)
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

