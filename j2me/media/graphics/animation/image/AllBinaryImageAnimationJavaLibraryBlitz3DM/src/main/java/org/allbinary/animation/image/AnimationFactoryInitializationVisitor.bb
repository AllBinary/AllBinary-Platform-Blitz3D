; jpackage org.allbinary.animation.image
; jclass AnimationFactoryInitializationVisitor extends Object
; jfield AnimationFactoryInitializationVisitor width height dx dy originalDx originalDy
Global AnimationFactoryInitializationVisitor__sinit% = 0
Function AnimationFactoryInitializationVisitor__clinit%()
    If (AnimationFactoryInitializationVisitor__sinit <> 0) Then
        Return 0
    EndIf
    AnimationFactoryInitializationVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AnimationFactoryInitializationVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnimationFactoryInitializationVisitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnimationFactoryInitializationVisitor__initFields(this)
    Return 0
End Function
Function AnimationFactoryInitializationVisitor__new_0%()
    Local this%
    AnimationFactoryInitializationVisitor__clinit()
    this = jnew(jcid_AnimationFactoryInitializationVisitor, jsize_AnimationFactoryInitializationVisitor)
    AnimationFactoryInitializationVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationFactoryInitializationVisitor__m_visit_0%(this%)
    Return 0
    Return 0
End Function
Function AnimationFactoryInitializationVisitor__m_toString_0%(this%)
    Local l_commonSeps%, l_commonLabels%, l_stringBuffer%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendfloat_1__hD(jm_append_1__hS(l_stringBuffer, jgetf_DX_LABEL(PositionStrings__s_getInstance_0())), jl2d(AnimationFactoryInitializationVisitor__uget_dx(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendfloat_1__hD(jm_append_1__hS(l_stringBuffer, jgetf_DY_LABEL(PositionStrings__s_getInstance_0())), jl2d(AnimationFactoryInitializationVisitor__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, AnimationFactoryInitializationVisitor__uget_width(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, AnimationFactoryInitializationVisitor__uget_height(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

