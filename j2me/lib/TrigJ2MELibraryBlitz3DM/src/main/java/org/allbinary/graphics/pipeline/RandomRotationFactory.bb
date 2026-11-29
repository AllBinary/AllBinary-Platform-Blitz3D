; jpackage org.allbinary.graphics.pipeline
; jclass RandomRotationFactory extends Object
; jfield RandomRotationFactory myRandomFactory angleFactory
Global RandomRotationFactory__sinit% = 0
Global RandomRotationFactory__sv_instance% = 0
Function RandomRotationFactory__sget_instance%()
    RandomRotationFactory__clinit()
    Return RandomRotationFactory__sv_instance
    Return 0
End Function
Function RandomRotationFactory__sset_instance%(v%)
    RandomRotationFactory__clinit()
    RandomRotationFactory__sv_instance = v
    Return v
    Return 0
End Function
Function RandomRotationFactory__clinit%()
    If (RandomRotationFactory__sinit <> 0) Then
        Return 0
    EndIf
    RandomRotationFactory__sinit = 1
    Object__clinit()
    RandomRotationFactory__sv_instance = RandomRotationFactory__new_0()
    Return 0
    Return 0
End Function
Function RandomRotationFactory__initFields%(this%)
    RandomRotationFactory__uset_myRandomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RandomRotationFactory__uset_angleFactory(this, AngleFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RandomRotationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RandomRotationFactory__initFields(this)
    Return 0
End Function
Function RandomRotationFactory__new_0%()
    Local this%
    RandomRotationFactory__clinit()
    this = jnew(jcid_RandomRotationFactory, jsize_RandomRotationFactory)
    RandomRotationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RandomRotationFactory__s_getInstance_0%()
    RandomRotationFactory__clinit()
    Return RandomRotationFactory__sget_instance()
    Return 0
    Return 0
End Function
Function RandomRotationFactory__m_getInstanceList_2__pOI%(this%, p_vector%, p_howMuch%)
    Local l_vector%, l_howMuch%, l_graphicsPipe%
    l_vector = p_vector
    l_howMuch = p_howMuch
    l_graphicsPipe = BasicGraphicsPipeline__new_1(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createMatrix_0(l_graphicsPipe)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_rotateToAngle_1__hU(l_graphicsPipe, jm_getAt_1__hI(RandomRotationFactory__uget_angleFactory(this), jm_getNextRandomAngle_1__hI(this, l_howMuch)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getMatrix_0(l_graphicsPipe)
    Return 0
    Return 0
End Function
Function RandomRotationFactory__m_getNextRandomAngle_1__pI%(this%, p_howMuch%)
    Local l_howMuch%
    l_howMuch = p_howMuch
    Return jm_getNextInt_1__hI(RandomRotationFactory__uget_myRandomFactory(this), (l_howMuch * 10))
    Return 0
    Return 0
End Function

