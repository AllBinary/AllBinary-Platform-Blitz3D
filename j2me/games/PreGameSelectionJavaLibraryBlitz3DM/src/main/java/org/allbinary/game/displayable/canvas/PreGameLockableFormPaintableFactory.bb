; jpackage org.allbinary.game.displayable.canvas
; jclass PreGameLockableFormPaintableFactory extends ItemPaintableFactory
; jfield PreGameLockableFormPaintableFactory lockedIndex
Global PreGameLockableFormPaintableFactory__sinit% = 0
Function PreGameLockableFormPaintableFactory__clinit%()
    If (PreGameLockableFormPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    PreGameLockableFormPaintableFactory__sinit = 1
    ItemPaintableFactory__clinit()
    Return 0
    Return 0
End Function
Function PreGameLockableFormPaintableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreGameLockableFormPaintableFactory__init_1%(this%, p_lockedIndex%)
    Local l_lockedIndex%
    l_lockedIndex = p_lockedIndex
    ItemPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameLockableFormPaintableFactory__initFields(this)
    PreGameLockableFormPaintableFactory__uset_lockedIndex(this, l_lockedIndex)
    Return 0
    Return 0
End Function
Function PreGameLockableFormPaintableFactory__new_1%(p_lockedIndex%)
    Local this%
    PreGameLockableFormPaintableFactory__clinit()
    this = jnew(jcid_PreGameLockableFormPaintableFactory, jsize_PreGameLockableFormPaintableFactory)
    PreGameLockableFormPaintableFactory__init_1(this, p_lockedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreGameLockableFormPaintableFactory__m_getInstanceItemPaintable_1__pO%(this%, p_paintableForm%)
    Local l_paintableForm%
    l_paintableForm = p_paintableForm
    Return PreGameLockablePaintable__new_2(l_paintableForm, PreGameLockableFormPaintableFactory__uget_lockedIndex(this))
    Return 0
    Return 0
End Function

