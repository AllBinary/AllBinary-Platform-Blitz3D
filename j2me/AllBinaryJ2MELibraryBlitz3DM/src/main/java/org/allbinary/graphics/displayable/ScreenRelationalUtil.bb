; jpackage org.allbinary.graphics.displayable
; jclass ScreenRelationalUtil extends Object
Global ScreenRelationalUtil__sinit% = 0
Global ScreenRelationalUtil__sv_instance% = 0
Function ScreenRelationalUtil__sget_instance%()
    ScreenRelationalUtil__clinit()
    Return ScreenRelationalUtil__sv_instance
    Return 0
End Function
Function ScreenRelationalUtil__sset_instance%(v%)
    ScreenRelationalUtil__clinit()
    ScreenRelationalUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ScreenRelationalUtil__clinit%()
    If (ScreenRelationalUtil__sinit <> 0) Then
        Return 0
    EndIf
    ScreenRelationalUtil__sinit = 1
    Object__clinit()
    ScreenRelationalUtil__sv_instance = ScreenRelationalUtil__new_0()
    Return 0
    Return 0
End Function
Function ScreenRelationalUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenRelationalUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenRelationalUtil__initFields(this)
    Return 0
End Function
Function ScreenRelationalUtil__new_0%()
    Local this%
    ScreenRelationalUtil__clinit()
    this = jnew(jcid_ScreenRelationalUtil, jsize_ScreenRelationalUtil)
    ScreenRelationalUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenRelationalUtil__s_getInstance_0%()
    ScreenRelationalUtil__clinit()
    Return ScreenRelationalUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ScreenRelationalUtil__m_getScaleImage_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return jm_getScaleWH_2__hII(this, jm_getWidth_0(l_image), jm_getHeight_0(l_image))
    Return 0
    Return 0
End Function
Function ScreenRelationalUtil__m_getScaleWH_2__pII%(this%, p_aWidth%, p_aHeight%)
    Local l_aWidth%, l_aHeight%
    l_aWidth = p_aWidth
    l_aHeight = p_aHeight
    Return jm_getScaleWHA_3__hIII(this, l_aWidth, l_aHeight, 20)
    Return 0
    Return 0
End Function
Function ScreenRelationalUtil__m_getScaleWHA_3__pIII%(this%, p_aWidth%, p_aHeight%, p_add%)
    Local l_aWidth%, l_aHeight%, l_add%, l_displayInfoSingleton%, l_last%, l_width%, l_height%
    Local l_largestSize%, l_scale%
    l_aWidth = p_aWidth
    l_aHeight = p_aHeight
    l_add = p_add
    l_displayInfoSingleton = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_last = jm_getLast_0(l_displayInfoSingleton)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jl2d(jr_aget(l_last, jgetf_WIDTH(l_displayInfoSingleton)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jl2d(jr_aget(l_last, jgetf_HEIGHT(l_displayInfoSingleton)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_largestSize = l_width
    If (jf(l_largestSize) < jf(l_height)) Then
        l_largestSize = l_height
    EndIf
    l_scale = jd((jf((l_largestSize)) / jf(jl2d(l_aWidth))))
    Return l_scale
    Return 0
    Return 0
End Function
Function ScreenRelationalUtil__m_getScaledHeight_2__pII%(this%, p_aWidth%, p_aHeight%)
    Local l_aWidth%, l_aHeight%
    l_aWidth = p_aWidth
    l_aHeight = p_aHeight
    Return jr_d2i((jd((jf(jm_getScaleWH_2__hII(this, l_aWidth, l_aHeight)) * jf(jl2d(l_aHeight))))))
    Return 0
    Return 0
End Function
Function ScreenRelationalUtil__m_getScaledHeightAdd_3__pIII%(this%, p_aWidth%, p_aHeight%, p_add%)
    Local l_aWidth%, l_aHeight%, l_add%
    l_aWidth = p_aWidth
    l_aHeight = p_aHeight
    l_add = p_add
    Return jr_d2i((jd((jf(jm_getScaleWHA_3__hIII(this, l_aWidth, l_aHeight, l_add)) * jf(jl2d(l_aHeight))))))
    Return 0
    Return 0
End Function

