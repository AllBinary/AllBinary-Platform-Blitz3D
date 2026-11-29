; jpackage org.allbinary.graphics.pipeline
; jclass RandomTranslation extends Object
Global RandomTranslation__sinit% = 0
Function RandomTranslation__clinit%()
    If (RandomTranslation__sinit <> 0) Then
        Return 0
    EndIf
    RandomTranslation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RandomTranslation__initFields%(this%)
    Return 0
    Return 0
End Function
Function RandomTranslation__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RandomTranslation__initFields(this)
    Return 0
End Function
Function RandomTranslation__new_0%()
    Local this%
    RandomTranslation__clinit()
    this = jnew(jcid_RandomTranslation, jsize_RandomTranslation)
    RandomTranslation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RandomTranslation__s_getInstance_2__pOI%(p_vector%, p_howMuch%)
    Local l_vector%, l_howMuch%, l_myRandomFactory%, l_x%, l_y%, l_graphicsPipe%
    RandomTranslation__clinit()
    l_vector = p_vector
    l_howMuch = p_howMuch
    l_myRandomFactory = MyRandomFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = (0 - jm_getNextInt_1__hI(l_myRandomFactory, l_howMuch))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getNextInt_1__hI(l_myRandomFactory, l_howMuch)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicsPipe = BasicGraphicsPipeline__new_1(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createMatrix_0(l_graphicsPipe)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_translate_2__hII(l_graphicsPipe, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getMatrix_0(l_graphicsPipe)
    Return 0
    Return 0
End Function

