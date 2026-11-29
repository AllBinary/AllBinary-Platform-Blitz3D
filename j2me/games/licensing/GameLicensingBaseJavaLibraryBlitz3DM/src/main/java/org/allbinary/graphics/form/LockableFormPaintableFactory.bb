; jpackage org.allbinary.graphics.form
; jclass LockableFormPaintableFactory extends ItemPaintableFactory
; jfield LockableFormPaintableFactory lockedIndex
Global LockableFormPaintableFactory__sinit% = 0
Function LockableFormPaintableFactory__clinit%()
    If (LockableFormPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    LockableFormPaintableFactory__sinit = 1
    ItemPaintableFactory__clinit()
    Return 0
    Return 0
End Function
Function LockableFormPaintableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LockableFormPaintableFactory__init_1%(this%, p_lockedIndex%)
    Local l_lockedIndex%
    l_lockedIndex = p_lockedIndex
    ItemPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LockableFormPaintableFactory__initFields(this)
    LockableFormPaintableFactory__uset_lockedIndex(this, l_lockedIndex)
    Return 0
    Return 0
End Function
Function LockableFormPaintableFactory__new_1%(p_lockedIndex%)
    Local this%
    LockableFormPaintableFactory__clinit()
    this = jnew(jcid_LockableFormPaintableFactory, jsize_LockableFormPaintableFactory)
    LockableFormPaintableFactory__init_1(this, p_lockedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LockableFormPaintableFactory__m_getInstanceItemPaintable_1__pO%(this%, p_paintableForm%)
    Local l_paintableForm%
    l_paintableForm = p_paintableForm
    Return LockablePaintable__new_1(LockableFormPaintableFactory__uget_lockedIndex(this))
    Return 0
    Return 0
End Function

