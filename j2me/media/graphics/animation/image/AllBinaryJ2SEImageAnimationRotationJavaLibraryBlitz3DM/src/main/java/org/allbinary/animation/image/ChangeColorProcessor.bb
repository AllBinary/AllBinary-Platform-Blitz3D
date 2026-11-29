; jpackage org.allbinary.animation.image
; jclass ChangeColorProcessor extends ModifierBaseProcessor
Global ChangeColorProcessor__sinit% = 0
Global ChangeColorProcessor__sv_instanceC% = 0
Function ChangeColorProcessor__sget_instanceC%()
    ChangeColorProcessor__clinit()
    Return ChangeColorProcessor__sv_instanceC
    Return 0
End Function
Function ChangeColorProcessor__sset_instanceC%(v%)
    ChangeColorProcessor__clinit()
    ChangeColorProcessor__sv_instanceC = v
    Return v
    Return 0
End Function
Function ChangeColorProcessor__clinit%()
    If (ChangeColorProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ChangeColorProcessor__sinit = 1
    ModifierBaseProcessor__clinit()
    ChangeColorProcessor__sv_instanceC = ChangeColorProcessor__new_0()
    Return 0
    Return 0
End Function
Function ChangeColorProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ChangeColorProcessor__init_0%(this%)
    ModifierBaseProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ChangeColorProcessor__initFields(this)
    Return 0
End Function
Function ChangeColorProcessor__new_0%()
    Local this%
    ChangeColorProcessor__clinit()
    this = jnew(jcid_ChangeColorProcessor, jsize_ChangeColorProcessor)
    ChangeColorProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ChangeColorProcessor__s_getInstance_0%()
    ChangeColorProcessor__clinit()
    Return ChangeColorProcessor__sget_instanceC()
    Return 0
    Return 0
End Function
Function ChangeColorProcessor__m_updateColor_5__pOOOIO%(this%, p_imageModifierUtil%, p_originalImage%, p_imageToShow%, p_index%, p_basicColor%)
    Local l_imageModifierUtil%, l_originalImage%, l_imageToShow%, l_index%, l_basicColor%
    l_imageModifierUtil = p_imageModifierUtil
    l_originalImage = p_originalImage
    l_imageToShow = p_imageToShow
    l_index = p_index
    l_basicColor = p_basicColor
    jm_changeColor_4__hOOIO(l_imageModifierUtil, l_originalImage, l_imageToShow, l_index, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

