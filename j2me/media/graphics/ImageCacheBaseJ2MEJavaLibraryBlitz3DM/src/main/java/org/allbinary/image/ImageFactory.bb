; jpackage org.allbinary.image
; jclass ImageFactory extends Object
Global ImageFactory__sinit% = 0
Global ImageFactory__sv_instance% = 0
Function ImageFactory__sget_instance%()
    ImageFactory__clinit()
    Return ImageFactory__sv_instance
    Return 0
End Function
Function ImageFactory__sset_instance%(v%)
    ImageFactory__clinit()
    ImageFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ImageFactory__clinit%()
    If (ImageFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageFactory__sinit = 1
    Object__clinit()
    ImageFactory__sv_instance = ImageFactory__new_0()
    Return 0
    Return 0
End Function
Function ImageFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageFactory__initFields(this)
    Return 0
End Function
Function ImageFactory__new_0%()
    Local this%
    ImageFactory__clinit()
    this = jnew(jcid_ImageFactory, jsize_ImageFactory)
    ImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageFactory__s_getInstance_0%()
    ImageFactory__clinit()
    Return ImageFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ImageFactory__m_createImageUrl_1__pS%(this%, p_url%)
    Local l_url%
    l_url = p_url
    Return Image__s_createImage_1(l_url)
    Return 0
    Return 0
End Function
Function ImageFactory__m_createImage_3__pSII%(this%, p_caller%, p_width%, p_height%)
    Local l_caller%, l_width%, l_height%
    l_caller = p_caller
    l_width = p_width
    l_height = p_height
    Return jm_createImageWH_2__hII(MIDPUtil__s_getInstance_0(), l_width, l_height)
    Return 0
    Return 0
End Function
Function ImageFactory__m_createImageFromInputStream_2__pOO%(this%, p_key%, p_inputStream%)
    Local l_key%, l_inputStream%, l_image%
    l_key = p_key
    l_inputStream = p_inputStream
    l_image = jm_createImageFromInputStream_1__hO__xInputStream(MIDPUtil__s_getInstance_0(), l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageFactory__m_createImageFromInputStream_1__pO%(this%, p_inputStream%)
    Local l_inputStream%
    l_inputStream = p_inputStream
    Return jm_createImageFromInputStream_1__hO__xInputStream(MIDPUtil__s_getInstance_0(), l_inputStream)
    Return 0
    Return 0
End Function

