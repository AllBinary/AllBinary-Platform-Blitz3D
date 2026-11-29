; jpackage org.allbinary.graphics.form.item
; jclass ABCustomImageItem extends ABCustomItem
; jfield ABCustomImageItem yOffset
Global ABCustomImageItem__sinit% = 0
Function ABCustomImageItem__clinit%()
    If (ABCustomImageItem__sinit <> 0) Then
        Return 0
    EndIf
    ABCustomImageItem__sinit = 1
    ABCustomItem__clinit()
    Return 0
    Return 0
End Function
Function ABCustomImageItem__initFields%(this%)
    ABCustomImageItem__uset_yOffset(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABCustomImageItem__init_6%(this%, p_label%, p_image%, p_layout%, p_altText%, p_basicColor%, p_yOffset%)
    Local l_label%, l_image%, l_layout%, l_altText%, l_basicColor%, l_yOffset%
    l_label = p_label
    l_image = p_image
    l_layout = p_layout
    l_altText = p_altText
    l_basicColor = p_basicColor
    l_yOffset = p_yOffset
    ABCustomItem__init_3(this, l_label, l_basicColor, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABCustomImageItem__initFields(this)
    Return 0
    Return 0
End Function
Function ABCustomImageItem__new_6%(p_label%, p_image%, p_layout%, p_altText%, p_basicColor%, p_yOffset%)
    Local this%
    ABCustomImageItem__clinit()
    this = jnew(jcid_ABCustomImageItem, jsize_ABCustomImageItem)
    ABCustomImageItem__init_6(this, p_label, p_image, p_layout, p_altText, p_basicColor, p_yOffset)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABCustomImageItem__m_getImage_0%(this%)
    Return NullImage__sget_NULL_IMAGE()
    Return 0
    Return 0
End Function

