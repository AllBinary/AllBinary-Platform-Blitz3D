; jpackage org.allbinary.animation.image
; jclass ModifierBaseProcessor extends Object
Global ModifierBaseProcessor__sinit% = 0
Global ModifierBaseProcessor__sv_instance% = 0
Function ModifierBaseProcessor__sget_instance%()
    ModifierBaseProcessor__clinit()
    Return ModifierBaseProcessor__sv_instance
    Return 0
End Function
Function ModifierBaseProcessor__sset_instance%(v%)
    ModifierBaseProcessor__clinit()
    ModifierBaseProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function ModifierBaseProcessor__clinit%()
    If (ModifierBaseProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ModifierBaseProcessor__sinit = 1
    Object__clinit()
    ModifierBaseProcessor__sv_instance = ModifierBaseProcessor__new_0()
    Return 0
    Return 0
End Function
Function ModifierBaseProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ModifierBaseProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModifierBaseProcessor__initFields(this)
    Return 0
End Function
Function ModifierBaseProcessor__new_0%()
    Local this%
    ModifierBaseProcessor__clinit()
    this = jnew(jcid_ModifierBaseProcessor, jsize_ModifierBaseProcessor)
    ModifierBaseProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ModifierBaseProcessor__s_getInstance_0%()
    ModifierBaseProcessor__clinit()
    Return ModifierBaseProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function ModifierBaseProcessor__m_updateColor_5__pOOOIO%(this%, p_imageModifierUtil%, p_originalImage%, p_imageToShow%, p_index%, p_basicColor%)
    Local l_imageModifierUtil%, l_originalImage%, l_imageToShow%, l_index%, l_basicColor%
    l_imageModifierUtil = p_imageModifierUtil
    l_originalImage = p_originalImage
    l_imageToShow = p_imageToShow
    l_index = p_index
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function ModifierBaseProcessor__m_updateAlpha_5__pOOOII%(this%, p_imageModifierUtil%, p_originalImage%, p_imageToShow%, p_index%, p_alpha%)
    Local l_imageModifierUtil%, l_originalImage%, l_imageToShow%, l_index%, l_alpha%
    l_imageModifierUtil = p_imageModifierUtil
    l_originalImage = p_originalImage
    l_imageToShow = p_imageToShow
    l_index = p_index
    l_alpha = p_alpha
    Return 0
    Return 0
End Function

