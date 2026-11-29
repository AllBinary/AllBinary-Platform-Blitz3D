; jpackage org.allbinary.logic.java.anyType.clazz.loader
; jclass ClassLoaderUtil extends Object
Global ClassLoaderUtil__sinit% = 0
Function ClassLoaderUtil__clinit%()
    If (ClassLoaderUtil__sinit <> 0) Then
        Return 0
    EndIf
    ClassLoaderUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ClassLoaderUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ClassLoaderUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ClassLoaderUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ClassLoaderUtil__new_0%()
    Local this%
    ClassLoaderUtil__clinit()
    this = jnew(jcid_ClassLoaderUtil, jsize_ClassLoaderUtil)
    ClassLoaderUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ClassLoaderUtil__s_getName_1__pO%(p_anyType%)
    Local l_anyType%, l_classLoader%
    ClassLoaderUtil__clinit()
    l_anyType = p_anyType
    l_classLoader = jm_getClassLoader_0(jr_classNameOf(l_anyType))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_classLoader <> 0) Then
        Return jr_concat(jr_str(jls_a2a1680d328dc081), jr_classNameOf(l_classLoader))
    EndIf
    jthrow(Exception__new_1(jr_str(jls_71cc729cc29a1ecf)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_71cc729cc29a1ecf "Unable to get ClassLoader"
; jstr jls_a2a1680d328dc081 "ClassLoader: "

