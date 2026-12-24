; jpackage org.allbinary.logic.system.os
; jclass SystemProperties extends Object
; jfield SystemProperties commonStrings OS_NAME OS_ARCH OS_VERSION USER_HOME
Global SystemProperties__sinit% = 0
Global SystemProperties__sv_instance% = 0
Function SystemProperties__sget_instance%()
    SystemProperties__clinit()
    Return SystemProperties__sv_instance
    Return 0
End Function
Function SystemProperties__sset_instance%(v%)
    SystemProperties__clinit()
    SystemProperties__sv_instance = v
    Return v
    Return 0
End Function
Function SystemProperties__clinit%()
    If (SystemProperties__sinit <> 0) Then
        Return 0
    EndIf
    SystemProperties__sinit = 1
    Object__clinit()
    SystemProperties__sv_instance = SystemProperties__new_0()
    Return 0
    Return 0
End Function
Function SystemProperties__initFields%(this%)
    SystemProperties__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__uset_OS_NAME(this, jr_str(jls_bff5230db10417d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__uset_OS_ARCH(this, jr_str(jls_e4d27e8cc89c3d4c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__uset_OS_VERSION(this, jr_str(jls_e8ae3bd51b2af652))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__uset_USER_HOME(this, jr_str(jls_0b46720a14b051e3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__s_getInstance_0%()
    SystemProperties__clinit()
    Return SystemProperties__sget_instance()
    Return 0
    Return 0
End Function
Function SystemProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__initFields(this)
    Return 0
    Return 0
End Function
Function SystemProperties__new_0%()
    Local this%
    SystemProperties__clinit()
    this = jnew(jcid_SystemProperties, jsize_SystemProperties)
    SystemProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SystemProperties__m_getName_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_OS_NAME(this))
    Return 0
    Return 0
End Function
Function SystemProperties__m_getArch_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_OS_ARCH(this))
    Return 0
    Return 0
End Function
Function SystemProperties__m_getVersion_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_OS_VERSION(this))
    Return 0
    Return 0
End Function
Function SystemProperties__m_getUserHomePath_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_USER_HOME(this))
    Return 0
    Return 0
End Function
Function SystemProperties__m_getJavaHome_0%(this%)
    Local jreturn_N67156%, jt_0%, l_e%
    Repeat
        jreturn_N67156 = System__s_getProperty_1__hS(jr_str(jls_e01e80b77d854d9c))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jreturn_N67156
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(SystemProperties__uget_commonStrings(this)), this, jr_str(jls_5397310058a7d19f), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getTempDir_0%(this%)
    Local jreturn_N67357%, jt_0%, l_e%
    Repeat
        jreturn_N67357 = System__s_getProperty_1__hS(jr_str(jls_72fe8961e9cad6df))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jreturn_N67357
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(SystemProperties__uget_commonStrings(this)), this, jr_str(jls_007fbc850202e475), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getLibraryPath_0%(this%)
    Local jreturn_N67545%, jt_0%, l_e%
    Repeat
        jreturn_N67545 = System__s_getProperty_1__hS(jr_str(jls_23d614263166ca48))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jreturn_N67545
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(SystemProperties__uget_commonStrings(this)), this, jr_str(jls_dc1969cf39876422), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getClassPath_0%(this%)
    Local jreturn_N67742%, jt_0%, l_e%
    Repeat
        jreturn_N67742 = System__s_getProperty_1__hS(jr_str(jls_64cf13a666c09982))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jreturn_N67742
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(SystemProperties__uget_commonStrings(this)), this, jr_str(jls_c550c84804a3e785), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getUserHome_0%(this%)
    Local jreturn_N67935%, jt_0%, l_e%
    Repeat
        jreturn_N67935 = System__s_getProperty_1__hS(jr_str(jls_0b46720a14b051e3))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jreturn_N67935
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(SystemProperties__uget_commonStrings(this)), this, jr_str(jls_fff9ca7b297b7abc), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getUserDir_0%(this%)
    Local jreturn_N68132%, jt_0%, l_e%
    Repeat
        jreturn_N68132 = System__s_getProperty_1__hS(jr_str(jls_7048547f254b8054))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jreturn_N68132
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(SystemProperties__uget_commonStrings(this)), this, jr_str(jls_9a75a3bf1f38569e), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_printUsage_1__pO__xAny%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jr_println(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hO(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_dd86d86a524c9d2b)), jm_getClassPath_0(this)), jgetf_SPACE(CommonSeps__s_getInstance_0())), jm_getName_0(jr_classOfObject(l_anyType)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_007fbc850202e475 "getTempDir()"
; jstr jls_0b46720a14b051e3 "user.home"
; jstr jls_23d614263166ca48 "java.library.path"
; jstr jls_5397310058a7d19f "getJavaHome()"
; jstr jls_64cf13a666c09982 "java.class.path"
; jstr jls_7048547f254b8054 "user.dir"
; jstr jls_72fe8961e9cad6df "java.io.tmpdir"
; jstr jls_9a75a3bf1f38569e "getUserDir()"
; jstr jls_bff5230db10417d4 "os.name"
; jstr jls_c550c84804a3e785 "getClassPath()"
; jstr jls_dc1969cf39876422 "getLibraryPath()"
; jstr jls_dd86d86a524c9d2b "Usage: java -cp "
; jstr jls_e01e80b77d854d9c "java.java.home"
; jstr jls_e4d27e8cc89c3d4c "os.arch"
; jstr jls_e8ae3bd51b2af652 "os.version"
; jstr jls_fff9ca7b297b7abc "getUserHome()"

