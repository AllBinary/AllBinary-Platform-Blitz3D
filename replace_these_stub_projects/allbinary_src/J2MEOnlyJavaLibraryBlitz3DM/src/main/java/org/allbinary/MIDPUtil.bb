; jpackage org.allbinary
; jclass MIDPUtil extends Object
Global MIDPUtil__sinit% = 0
Global MIDPUtil__sv_instance% = 0
Function MIDPUtil__sget_instance%()
    MIDPUtil__clinit()
    Return MIDPUtil__sv_instance
    Return 0
End Function
Function MIDPUtil__sset_instance%(v%)
    MIDPUtil__clinit()
    MIDPUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MIDPUtil__clinit%()
    If (MIDPUtil__sinit <> 0) Then
        Return 0
    EndIf
    MIDPUtil__sinit = 1
    Object__clinit()
    MIDPUtil__sv_instance = MIDPUtil__new_0()
    Return 0
    Return 0
End Function
Function MIDPUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function MIDPUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MIDPUtil__initFields(this)
    Return 0
End Function
Function MIDPUtil__new_0%()
    Local this%
    MIDPUtil__clinit()
    this = jnew(jcid_MIDPUtil, jsize_MIDPUtil)
    MIDPUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MIDPUtil__s_getInstance_0%()
    MIDPUtil__clinit()
    Return MIDPUtil__sget_instance()
    Return 0
    Return 0
End Function
Function MIDPUtil__m_createImageWH_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%
    l_width = p_width
    l_height = p_height
    Return Image__s_createImageWH_2(l_width, l_height)
    Return 0
    Return 0
End Function
Function MIDPUtil__m_createImageFromByteArray_3__pAII%(this%, p_imageData%, p_imageOffset%, p_imageLength%)
    Local l_imageData%, l_imageOffset%, l_imageLength%
    l_imageData = p_imageData
    l_imageOffset = p_imageOffset
    l_imageLength = p_imageLength
    Return Image__s_createImageFromByteArray_3(l_imageData, l_imageOffset, l_imageLength)
    Return 0
    Return 0
End Function
Function MIDPUtil__m_createImageFromInputStream_1__pO%(this%, p_inputStream%)
    Local l_inputStream%
    l_inputStream = p_inputStream
    Return Image__s_createImageFromInputStream_1(l_inputStream)
    Return 0
    Return 0
End Function
Function MIDPUtil__m_createPlayerFromInputStream_2__pOS%(this%, p_inputStream%, p_type%)
    Local l_inputStream%, l_type%
    l_inputStream = p_inputStream
    l_type = p_type
    Return Manager__s_createPlayerFromInputStream_2(l_inputStream, l_type)
    Return 0
    Return 0
End Function
Function MIDPUtil__m_appendItem_2__pOO%(this%, p_form%, p_item%)
    Local l_form%, l_item%
    l_form = p_form
    l_item = p_item
    Return jm_appendItem_1(l_form, l_item)
    Return 0
    Return 0
End Function

