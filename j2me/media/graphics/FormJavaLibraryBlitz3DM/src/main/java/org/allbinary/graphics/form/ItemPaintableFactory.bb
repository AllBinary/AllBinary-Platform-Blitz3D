; jpackage org.allbinary.graphics.form
; jclass ItemPaintableFactory extends ItemPaintable
Global ItemPaintableFactory__sinit% = 0
Global ItemPaintableFactory__sv_instance% = 0
Function ItemPaintableFactory__sget_instance%()
    ItemPaintableFactory__clinit()
    Return ItemPaintableFactory__sv_instance
    Return 0
End Function
Function ItemPaintableFactory__sset_instance%(v%)
    ItemPaintableFactory__clinit()
    ItemPaintableFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ItemPaintableFactory__clinit%()
    If (ItemPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    ItemPaintableFactory__sinit = 1
    ItemPaintable__clinit()
    ItemPaintableFactory__sv_instance = ItemPaintableFactory__new_0()
    Return 0
    Return 0
End Function
Function ItemPaintableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemPaintableFactory__init_0%(this%)
    ItemPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ItemPaintableFactory__initFields(this)
    Return 0
End Function
Function ItemPaintableFactory__new_0%()
    Local this%
    ItemPaintableFactory__clinit()
    this = jnew(jcid_ItemPaintableFactory, jsize_ItemPaintableFactory)
    ItemPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ItemPaintableFactory__s_getInstance_0%()
    ItemPaintableFactory__clinit()
    Return ItemPaintableFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ItemPaintableFactory__m_getInstanceItemPaintable_1__pO%(this%, p_paintableForm%)
    Local l_paintableForm%
    l_paintableForm = p_paintableForm
    Return ItemPaintableFactory__sget_instance()
    Return 0
    Return 0
End Function

