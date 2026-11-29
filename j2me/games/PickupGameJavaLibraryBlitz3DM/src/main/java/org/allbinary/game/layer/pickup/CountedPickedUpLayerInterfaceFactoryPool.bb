; jpackage org.allbinary.game.layer.pickup
; jclass CountedPickedUpLayerInterfaceFactoryPool extends Object
; jfield CountedPickedUpLayerInterfaceFactoryPool list
Global CountedPickedUpLayerInterfaceFactoryPool__sinit% = 0
Global CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON% = 0
Function CountedPickedUpLayerInterfaceFactoryPool__sget_SINGLETON%()
    CountedPickedUpLayerInterfaceFactoryPool__clinit()
    Return CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__sset_SINGLETON%(v%)
    CountedPickedUpLayerInterfaceFactoryPool__clinit()
    CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__clinit%()
    If (CountedPickedUpLayerInterfaceFactoryPool__sinit <> 0) Then
        Return 0
    EndIf
    CountedPickedUpLayerInterfaceFactoryPool__sinit = 1
    Object__clinit()
    CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON = CountedPickedUpLayerInterfaceFactoryPool__new_0()
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedPickedUpLayerInterfaceFactoryPool__initFields(this)
    CountedPickedUpLayerInterfaceFactoryPool__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__new_0%()
    Local this%
    CountedPickedUpLayerInterfaceFactoryPool__clinit()
    this = jnew(jcid_CountedPickedUpLayerInterfaceFactoryPool, jsize_CountedPickedUpLayerInterfaceFactoryPool)
    CountedPickedUpLayerInterfaceFactoryPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__m_getList_0%(this%)
    Return CountedPickedUpLayerInterfaceFactoryPool__uget_list(this)
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__s_getInstance_0%()
    CountedPickedUpLayerInterfaceFactoryPool__clinit()
    Return CountedPickedUpLayerInterfaceFactoryPool__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactoryPool__s_init_0%()
    CountedPickedUpLayerInterfaceFactoryPool__clinit()
    CountedPickedUpLayerInterfaceFactoryPool__sset_SINGLETON(CountedPickedUpLayerInterfaceFactoryPool__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

