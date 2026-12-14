; jpackage org.allbinary.game.paint
; jclass MainGameDemoStatePaintable extends Paintable
; jfield MainGameDemoStatePaintable ownershipPaintableInterface menuPaintableInterface
Global MainGameDemoStatePaintable__sinit% = 0
Function MainGameDemoStatePaintable__clinit%()
    If (MainGameDemoStatePaintable__sinit <> 0) Then
        Return 0
    EndIf
    MainGameDemoStatePaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function MainGameDemoStatePaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MainGameDemoStatePaintable__init_2%(this%, p_ownershipPaintableInterface%, p_menuPaintableInterface%)
    Local l_ownershipPaintableInterface%, l_menuPaintableInterface%
    l_ownershipPaintableInterface = p_ownershipPaintableInterface
    l_menuPaintableInterface = p_menuPaintableInterface
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MainGameDemoStatePaintable__initFields(this)
    MainGameDemoStatePaintable__uset_ownershipPaintableInterface(this, l_ownershipPaintableInterface)
    MainGameDemoStatePaintable__uset_menuPaintableInterface(this, l_menuPaintableInterface)
    Return 0
    Return 0
End Function
Function MainGameDemoStatePaintable__new_2%(p_ownershipPaintableInterface%, p_menuPaintableInterface%)
    Local this%
    MainGameDemoStatePaintable__clinit()
    this = jnew(jcid_MainGameDemoStatePaintable, jsize_MainGameDemoStatePaintable)
    MainGameDemoStatePaintable__init_2(this, p_ownershipPaintableInterface, p_menuPaintableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MainGameDemoStatePaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(MainGameDemoStatePaintable__uget_menuPaintableInterface(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(MainGameDemoStatePaintable__uget_ownershipPaintableInterface(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MainGameDemoStatePaintable__m_getOwnershipPaintableInterface_0%(this%)
    Return MainGameDemoStatePaintable__uget_ownershipPaintableInterface(this)
    Return 0
    Return 0
End Function
Function MainGameDemoStatePaintable__m_getMenuPaintableInterface_0%(this%)
    Return MainGameDemoStatePaintable__uget_menuPaintableInterface(this)
    Return 0
    Return 0
End Function

