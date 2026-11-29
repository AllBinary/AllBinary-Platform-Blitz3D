; jpackage org.allbinary.input.motion.button
; jclass BasicTouchButtonCellPositionFactory extends Object
; jfield BasicTouchButtonCellPositionFactory logUtil commonStrings TOP_RIGHT TOP_LEFT SECOND_FROM_TOP_LEFT SECOND_FROM_TOP_RIGHT TOP_SECOND_FROM_LEFT TOP_SECOND_FROM_RIGHT BOTTOM_RIGHT BOTTOM_SECOND_FROM_RIGHT SECOND_FROM_BOTTOM_RIGHT THIRD_FROM_BOTTOM_RIGHT FOURTH_FROM_BOTTOM_RIGHT SECOND_FROM_BOTTOM_SECOND_FROM_RIGHT SECOND_FROM_BOTTOM_THIRD_FROM_RIGHT SECOND_FROM_BOTTOM_FOURTH_FROM_RIGHT BOTTOM_THIRD_FROM_RIGHT BOTTOM_FOURTH_FROM_RIGHT BOTTOM_SECOND_FROM_LEFT SECOND_FROM_BOTTOM_LEFT THIRD_FROM_BOTTOM_LEFT BOTTOM_LEFT SECOND_FROM_BOTTOM_SECOND_FROM_LEFT
Global BasicTouchButtonCellPositionFactory__sinit% = 0
Function BasicTouchButtonCellPositionFactory__clinit%()
    If (BasicTouchButtonCellPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicTouchButtonCellPositionFactory__initFields%(this%)
    BasicTouchButtonCellPositionFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchButtonCellPositionFactory__init_0%(this%)
    Local l_touchButtonLocationHelper%, l_cellPositionFactory%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__initFields(this)
    jm_putF_3__hSOS(BasicTouchButtonCellPositionFactory__uget_logUtil(this), jgetf_START(BasicTouchButtonCellPositionFactory__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(BasicTouchButtonCellPositionFactory__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonLocationHelper = TouchButtonLocationHelper__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellPositionFactory = CellPositionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_cellPositionFactory, jm_getTotalColumns_0(l_touchButtonLocationHelper), jm_getTotalRows_0(l_touchButtonLocationHelper))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_TOP_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_TOP_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 1), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_BOTTOM_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 0, (jm_getTotalRows_0(l_touchButtonLocationHelper) - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_BOTTOM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 1), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_BOTTOM_SECOND_FROM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 2), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 1), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_SECOND_FROM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 2), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_BOTTOM_SECOND_FROM_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 1, (jm_getTotalRows_0(l_touchButtonLocationHelper) - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 0, (jm_getTotalRows_0(l_touchButtonLocationHelper) - 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_SECOND_FROM_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 1, (jm_getTotalRows_0(l_touchButtonLocationHelper) - 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getTotalRows_0(l_touchButtonLocationHelper) > 2) Then
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 0, 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 1), 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_LEFT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
    EndIf
    If (jm_getTotalRows_0(l_touchButtonLocationHelper) >= 4) Then
        BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 1), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 3)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_FOURTH_FROM_BOTTOM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 1), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 0, (jm_getTotalRows_0(l_touchButtonLocationHelper) - 3)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_FOURTH_FROM_BOTTOM_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_LEFT(this, jgetf_NONE(l_cellPositionFactory))
    EndIf
    If (jm_getTotalColumns_0(l_touchButtonLocationHelper) >= 4) Then
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_THIRD_FROM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 3), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_FOURTH_FROM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 4), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_BOTTOM_THIRD_FROM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 3), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_BOTTOM_FOURTH_FROM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 4), (jm_getTotalRows_0(l_touchButtonLocationHelper) - 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_LEFT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, 1, 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_RIGHT(this, jm_getInstanceColRow_2__hII(l_cellPositionFactory, (jm_getTotalColumns_0(l_touchButtonLocationHelper) - 2), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_THIRD_FROM_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_FOURTH_FROM_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_BOTTOM_THIRD_FROM_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_BOTTOM_FOURTH_FROM_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_LEFT(this, jgetf_NONE(l_cellPositionFactory))
        BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_RIGHT(this, jgetf_NONE(l_cellPositionFactory))
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchButtonCellPositionFactory__new_0%()
    Local this%
    BasicTouchButtonCellPositionFactory__clinit()
    this = jnew(jcid_BasicTouchButtonCellPositionFactory, jsize_BasicTouchButtonCellPositionFactory)
    BasicTouchButtonCellPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

