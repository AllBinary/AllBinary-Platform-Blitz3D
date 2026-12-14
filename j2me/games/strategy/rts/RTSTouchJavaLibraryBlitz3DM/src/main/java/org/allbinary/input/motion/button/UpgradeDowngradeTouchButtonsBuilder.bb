; jpackage org.allbinary.input.motion.button
; jclass UpgradeDowngradeTouchButtonsBuilder extends BaseTouchInput
; jfield UpgradeDowngradeTouchButtonsBuilder logUtil
Global UpgradeDowngradeTouchButtonsBuilder__sinit% = 0
Function UpgradeDowngradeTouchButtonsBuilder__clinit%()
    If (UpgradeDowngradeTouchButtonsBuilder__sinit <> 0) Then
        Return 0
    EndIf
    UpgradeDowngradeTouchButtonsBuilder__sinit = 1
    BaseTouchInput__clinit()
    Return 0
    Return 0
End Function
Function UpgradeDowngradeTouchButtonsBuilder__initFields%(this%)
    UpgradeDowngradeTouchButtonsBuilder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpgradeDowngradeTouchButtonsBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UpgradeDowngradeTouchButtonsBuilder__initFields(this)
    Return 0
End Function
Function UpgradeDowngradeTouchButtonsBuilder__new_0%()
    Local this%
    UpgradeDowngradeTouchButtonsBuilder__clinit()
    this = jnew(jcid_UpgradeDowngradeTouchButtonsBuilder, jsize_UpgradeDowngradeTouchButtonsBuilder)
    UpgradeDowngradeTouchButtonsBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpgradeDowngradeTouchButtonsBuilder__m_getList_0%(this%)
    Local l_list%, l_touchButtonLocationHelper%, l_cellPositionFactory%, l_basicTouchButtonCellPositionFactory%
    Local jt_0%, l_commonButtons%, l_UP%, l_DOWN%, jt_1%, l_e%
    Repeat
        jm_putF_3__hSOS(UpgradeDowngradeTouchButtonsBuilder__uget_logUtil(this), jgetf_START(UpgradeDowngradeTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(UpgradeDowngradeTouchButtonsBuilder__uget_commonStrings(this)))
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
        l_cellPositionFactory = CellPositionFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicTouchButtonCellPositionFactory = BasicTouchButtonCellPositionFactory__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jgetf_SECOND_FROM_TOP_LEFT(l_basicTouchButtonCellPositionFactory) <> jgetf_NONE(l_cellPositionFactory))
        If jt_0 Then
            jt_0 = (jgetf_SECOND_FROM_TOP_RIGHT(l_basicTouchButtonCellPositionFactory) <> jgetf_NONE(l_cellPositionFactory))
        EndIf
        If jt_0 Then
            l_commonButtons = CommonButtons__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_UP = TouchButton__s_createButton_6__hUUUUII(jgetf_SPECIAL_BUTTON_TWO(BasicTouchInputFactory__s_getInstance_0()), TouchButtonUpgradeResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_SECOND_FROM_TOP_LEFT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_DOWN = TouchButton__s_createButton_6__hUUUUII(jgetf_SPECIAL_BUTTON_ONE(BasicTouchInputFactory__s_getInstance_0()), TouchButtonDowngradeResource__s_getInstance_0(), jgetf_NORMAL_BUTTON(l_commonButtons), jgetf_SECOND_FROM_TOP_RIGHT(l_basicTouchButtonCellPositionFactory), jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper), jm_getRowsRemainderHalf_0(l_touchButtonLocationHelper))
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
        EndIf
        Return l_list
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(UpgradeDowngradeTouchButtonsBuilder__uget_logUtil(this), jgetf_EXCEPTION(UpgradeDowngradeTouchButtonsBuilder__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(UpgradeDowngradeTouchButtonsBuilder__uget_commonStrings(this)), l_e)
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

