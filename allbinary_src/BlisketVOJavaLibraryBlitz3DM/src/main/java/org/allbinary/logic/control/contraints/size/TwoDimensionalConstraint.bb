; jpackage org.allbinary.logic.control.contraints.size
; jclass TwoDimensionalConstraint extends Object implements TwoDimensionalConstraintInterface
; jfield TwoDimensionalConstraint widthSizeConstraintInterface heightSizeConstraintInterface
Global TwoDimensionalConstraint__sinit% = 0
Function TwoDimensionalConstraint__clinit%()
    If (TwoDimensionalConstraint__sinit <> 0) Then
        Return 0
    EndIf
    TwoDimensionalConstraint__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TwoDimensionalConstraint__initFields%(this%)
    Return 0
    Return 0
End Function
Function TwoDimensionalConstraint__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TwoDimensionalConstraint__initFields(this)
    Return 0
    Return 0
End Function
Function TwoDimensionalConstraint__new_1%(p_node%)
    Local this%
    TwoDimensionalConstraint__clinit()
    this = jnew(jcid_TwoDimensionalConstraint, jsize_TwoDimensionalConstraint)
    TwoDimensionalConstraint__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TwoDimensionalConstraint__m_getHeight_0%(this%)
    Return TwoDimensionalConstraint__uget_heightSizeConstraintInterface(this)
    Return 0
    Return 0
End Function
Function TwoDimensionalConstraint__m_getWidth_0%(this%)
    Return TwoDimensionalConstraint__uget_widthSizeConstraintInterface(this)
    Return 0
    Return 0
End Function
Function TwoDimensionalConstraint__m_setHeight_1__pO%(this%, p_heightSizeConstraintInterface%)
    Local l_heightSizeConstraintInterface%
    l_heightSizeConstraintInterface = p_heightSizeConstraintInterface
    TwoDimensionalConstraint__uset_heightSizeConstraintInterface(this, l_heightSizeConstraintInterface)
    Return 0
    Return 0
End Function
Function TwoDimensionalConstraint__m_setWidth_1__pO%(this%, p_widthSizeConstraintInterface%)
    Local l_widthSizeConstraintInterface%
    l_widthSizeConstraintInterface = p_widthSizeConstraintInterface
    TwoDimensionalConstraint__uset_widthSizeConstraintInterface(this, l_widthSizeConstraintInterface)
    Return 0
    Return 0
End Function

