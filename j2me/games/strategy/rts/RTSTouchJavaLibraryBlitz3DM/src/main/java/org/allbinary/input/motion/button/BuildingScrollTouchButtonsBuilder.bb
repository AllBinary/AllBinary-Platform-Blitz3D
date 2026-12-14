; jpackage org.allbinary.input.motion.button
; jclass BuildingScrollTouchButtonsBuilder extends BaseTouchInput
; jfield BuildingScrollTouchButtonsBuilder logUtil
Global BuildingScrollTouchButtonsBuilder__sinit% = 0
Function BuildingScrollTouchButtonsBuilder__clinit%()
    If (BuildingScrollTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    BuildingScrollTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
    Return 0
    Return 0
End Function
Function BuildingScrollTouchButtonsBuilder__initFields%(this%)
    BuildingScrollTouchButtonsBuilder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingScrollTouchButtonsBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BuildingScrollTouchButtonsBuilder__initFields(this)
    Return 0
End Function
Function BuildingScrollTouchButtonsBuilder__new_0%()
    Local this%
    BuildingScrollTouchButtonsBuilder__clinit()
    this = jnew(jcid_BuildingScrollTouchButtonsBuilder, jsize_BuildingScrollTouchButtonsBuilder)
    BuildingScrollTouchButtonsBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingScrollTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, l_touchButtonLocationHelper%, l_commonButtons%, l_basicTouchButtonCellPositionFactory%
    Local l_LEFT%, l_RIGHT%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(BuildingScrollTouchButtonsBuilder__uget_logUtil(this), jgetf_START(BuildingScrollTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(BuildingScrollTouchButtonsBuilder__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(BuildingScrollTouchButtonsBuilder__uget_logUtil(this), jgetf_EXCEPTION(BuildingScrollTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(BuildingScrollTouchButtonsBuilder__uget_commonStrings(this)), l_e)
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

