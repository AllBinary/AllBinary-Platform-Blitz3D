; jpackage org.allbinary.media
; jclass DisplaysUtil extends Object
Global DisplaysUtil__sinit% = 0
Global DisplaysUtil__sv_instance% = 0
Function DisplaysUtil__sget_instance%()
    DisplaysUtil__clinit()
    Return DisplaysUtil__sv_instance
    Return 0
End Function
Function DisplaysUtil__sset_instance%(v%)
    DisplaysUtil__clinit()
    DisplaysUtil__sv_instance = v
    Return v
    Return 0
End Function
Function DisplaysUtil__clinit%()
    If (DisplaysUtil__sinit <> 0) Then
        Return 0
    EndIf
    DisplaysUtil__sinit = 1
    Object__clinit()
    DisplaysUtil__sv_instance = DisplaysUtil__new_0()
    Return 0
    Return 0
End Function
Function DisplaysUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function DisplaysUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DisplaysUtil__initFields(this)
    Return 0
End Function
Function DisplaysUtil__new_0%()
    Local this%
    DisplaysUtil__clinit()
    this = jnew(jcid_DisplaysUtil, jsize_DisplaysUtil)
    DisplaysUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DisplaysUtil__s_getInstance_0%()
    DisplaysUtil__clinit()
    Return DisplaysUtil__sget_instance()
    Return 0
    Return 0
End Function
Function DisplaysUtil__m_getPrimaryScreenSize_0%(this%)
    Local l_dimension%
    l_dimension = jm_getScreenSize_0(Toolkit__s_getDefaultToolkit_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), jgetf_width(l_dimension), jgetf_height(l_dimension))
    Return 0
    Return 0
End Function
Function DisplaysUtil__m_getScreenSizesAsRectangleArray_0%(this%)
    Local l_graphicsEnvironment%, l_graphicsDeviceArray%, l_graphicsDevice%, l_displayMode%
    Local l_rectangle%, l_size%, l_rectangleArray%, l_index%, jfirst_N67116%
    l_graphicsEnvironment = GraphicsEnvironment__s_getLocalGraphicsEnvironment_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicsDeviceArray = jm_getScreenDevices_0(l_graphicsEnvironment)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicsDevice = 0
    l_displayMode = 0
    l_rectangle = 0
    l_size = jr_alen(l_graphicsDeviceArray)
    l_rectangleArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67116 = 1
    Repeat
        If (Not jfirst_N67116) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67116 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_graphicsDevice = jr_aget(l_graphicsDeviceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_displayMode = jm_getDisplayMode_0(l_graphicsDevice)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rectangle = Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), jm_getWidth_0(l_displayMode), jm_getHeight_0(l_displayMode))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_rectangleArray, l_index, l_rectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_rectangleArray
    Return 0
    Return 0
End Function

