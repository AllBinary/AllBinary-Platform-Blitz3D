; jpackage org.allbinary.game.layer.hud.basic
; jclass ImageHealthGraphic extends HealthGraphic
; jfield ImageHealthGraphic image
Global ImageHealthGraphic__sinit% = 0
Function ImageHealthGraphic__clinit%()
    If (ImageHealthGraphic__sinit <> 0) Then
        Return 0
    EndIf
    ImageHealthGraphic__sinit = 1
    HealthGraphic__clinit()
    Return 0
    Return 0
End Function
Function ImageHealthGraphic__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageHealthGraphic__init_4%(this%, p_animationInterface%, p_healthInterface%, p_location%, p_direction%)
    Local l_animationInterface%, l_healthInterface%, l_location%, l_direction%, l_imageCacheFactory%
    Local l_numOfHealth%, jfirst_N71179%, jfirst_N71337%, l_index%, jfirst_N71345%
    l_animationInterface = p_animationInterface
    l_healthInterface = p_healthInterface
    l_location = p_location
    l_direction = p_direction
    HealthGraphic__init_4(this, l_animationInterface, l_healthInterface, l_location, l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageHealthGraphic__initFields(this)
    ImageHealthGraphic__uset_image(this, jr_newArray(jm_getMaxHealth_0(ImageHealthGraphic__uget_healthInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageCacheFactory = ImageCacheFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numOfHealth = 0
    jfirst_N71179 = 1
    Repeat
        If (Not jfirst_N71179) Then
            l_numOfHealth = (l_numOfHealth + 1)
        EndIf
        jfirst_N71179 = 0
        If (Not (l_numOfHealth <= ImageHealthGraphic__uget_max(this))) Then
            Exit
        EndIf
        jr_aset(ImageHealthGraphic__uget_image(this), l_numOfHealth, jm_get_3__hOII(l_imageCacheFactory, this, (l_numOfHealth + (1 * 10)), 10))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numOfHealth = 0
    jfirst_N71337 = 1
    Repeat
        If (Not jfirst_N71337) Then
            l_numOfHealth = (l_numOfHealth + 1)
        EndIf
        jfirst_N71337 = 0
        If (Not (l_numOfHealth <= ImageHealthGraphic__uget_max(this))) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71345 = 1
        Repeat
            If (Not jfirst_N71345) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71345 = 0
            If (Not (l_index < l_numOfHealth)) Then
                Exit
            EndIf
            jm_paint_3__hUII(ImageHealthGraphic__uget_animationInterface(this), jm_getGraphics_0(jr_aget(ImageHealthGraphic__uget_image(this), l_numOfHealth)), (l_numOfHealth * 10), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageHealthGraphic__new_4%(p_animationInterface%, p_healthInterface%, p_location%, p_direction%)
    Local this%
    ImageHealthGraphic__clinit()
    this = jnew(jcid_ImageHealthGraphic, jsize_ImageHealthGraphic)
    ImageHealthGraphic__init_4(this, p_animationInterface, p_healthInterface, p_location, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageHealthGraphic__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_drawImage_4__hOUUI(l_graphics, jr_aget(ImageHealthGraphic__uget_image(this), ImageHealthGraphic__uget_max(this)), ImageHealthGraphic__uget_x(this), ImageHealthGraphic__uget_y(this), Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

