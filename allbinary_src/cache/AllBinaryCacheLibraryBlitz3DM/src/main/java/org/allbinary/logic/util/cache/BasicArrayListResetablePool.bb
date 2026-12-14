; jpackage org.allbinary.logic.util.cache
; jclass BasicArrayListResetablePool extends AbstractArrayListPool
Global BasicArrayListResetablePool__sinit% = 0
Function BasicArrayListResetablePool__clinit%()
    If (BasicArrayListResetablePool__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayListResetablePool__sinit = 1
    AbstractArrayListPool__clinit()
    Return 0
    Return 0
End Function
Function BasicArrayListResetablePool__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicArrayListResetablePool__init_1%(this%, p_cacheableInterfaceFactoryInterface%)
    Local l_cacheableInterfaceFactoryInterface%
    l_cacheableInterfaceFactoryInterface = p_cacheableInterfaceFactoryInterface
    AbstractArrayListPool__init_1(this, l_cacheableInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayListResetablePool__initFields(this)
    Return 0
    Return 0
End Function
Function BasicArrayListResetablePool__new_1%(p_cacheableInterfaceFactoryInterface%)
    Local this%
    BasicArrayListResetablePool__clinit()
    this = jnew(jcid_BasicArrayListResetablePool, jsize_BasicArrayListResetablePool)
    BasicArrayListResetablePool__init_1(this, p_cacheableInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicArrayListResetablePool__m_clear_0%(this%)
    Return 0
    Return 0
End Function
Function BasicArrayListResetablePool__m_remove_1__pO%(this%, p_key%)
    Local l_key%, l_size%
    l_key = p_key
    l_size = jm_size_0(BasicArrayListResetablePool__uget_buffers(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        Return jm_removeAt_1__hI(BasicArrayListResetablePool__uget_buffers(this), (l_size - 1))
    Else
        Return jm_getInstance_1__hO__xAny(BasicArrayListResetablePool__uget_cacheableInterfaceFactoryInterface(this), l_key)
    EndIf
    Return 0
    Return 0
End Function

