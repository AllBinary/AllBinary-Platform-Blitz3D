; jpackage org.allbinary.logic.java.proxy
; jclass InterfaceCastProxy extends Object implements InvocationHandler
; jfield InterfaceCastProxy anyType
Global InterfaceCastProxy__sinit% = 0
Function InterfaceCastProxy__clinit%()
    If (InterfaceCastProxy__sinit <> 0) Then
        Return 0
    EndIf
    InterfaceCastProxy__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InterfaceCastProxy__initFields%(this%)
    Return 0
    Return 0
End Function
Function InterfaceCastProxy__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InterfaceCastProxy__initFields(this)
    InterfaceCastProxy__uset_anyType(this, l_anyType)
    Return 0
    Return 0
End Function
Function InterfaceCastProxy__new_1%(p_anyType%)
    Local this%
    InterfaceCastProxy__clinit()
    this = jnew(jcid_InterfaceCastProxy, jsize_InterfaceCastProxy)
    InterfaceCastProxy__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InterfaceCastProxy__s_newInstance_1__pO%(p_anyType%)
    Local l_anyType%
    InterfaceCastProxy__clinit()
    l_anyType = p_anyType
    Return Proxy__s_newProxyInstance_3__hUUO(jm_getClassLoader_0(jr_classNameOf(l_anyType)), jm_getInterfaces_0(jr_classNameOf(l_anyType)), InterfaceCastProxy__new_1(l_anyType))
    Return 0
    Return 0
End Function
Function InterfaceCastProxy__m_invoke_3__pOOA%(this%, p_proxyObject%, p_proxyMethod%, p_proxyArgs%)
    Local l_proxyObject%, l_proxyMethod%, l_proxyArgs%, l_methodName%, l_realMethod%
    l_proxyObject = p_proxyObject
    l_proxyMethod = p_proxyMethod
    l_proxyArgs = p_proxyArgs
    l_methodName = jm_getName_0(l_proxyMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_realMethod = jm_getMethod_2__hSU(jr_classNameOf(InterfaceCastProxy__uget_anyType(this)), l_methodName, jm_getParameterTypes_0(l_proxyMethod))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isAccessible_0(l_realMethod) = 0) Then
        jm_setAccessible_1__hZ(l_realMethod, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_invoke_2__hOA(l_proxyMethod, InterfaceCastProxy__uget_anyType(this), l_proxyArgs)
    Return 0
    Return 0
End Function

