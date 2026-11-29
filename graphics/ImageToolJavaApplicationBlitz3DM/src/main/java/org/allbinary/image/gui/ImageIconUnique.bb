; jpackage org.allbinary.image.gui
; jclass ImageIconUnique extends ImageIcon
; jfield ImageIconUnique id
Global ImageIconUnique__sinit% = 0
Function ImageIconUnique__clinit%()
    If (ImageIconUnique__sinit <> 0) Then
        Return 0
    EndIf
    ImageIconUnique__sinit = 1
    ImageIcon__clinit()
    Return 0
    Return 0
End Function
Function ImageIconUnique__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageIconUnique__init_2%(this%, p_bufferedImage%, p_index%)
    Local l_bufferedImage%, l_index%
    l_bufferedImage = p_bufferedImage
    l_index = p_index
    ImageIcon__init_1(this, l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageIconUnique__initFields(this)
    jm_setId_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageIconUnique__new_2%(p_bufferedImage%, p_index%)
    Local this%
    ImageIconUnique__clinit()
    this = jnew(jcid_ImageIconUnique, jsize_ImageIconUnique)
    ImageIconUnique__init_2(this, p_bufferedImage, p_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageIconUnique__m_getId_0%(this%)
    Return ImageIconUnique__uget_id(this)
    Return 0
    Return 0
End Function
Function ImageIconUnique__m_setId_1__pI%(this%, p_id%)
    Local l_id%
    l_id = p_id
    ImageIconUnique__uset_id(this, l_id)
    Return 0
    Return 0
End Function

