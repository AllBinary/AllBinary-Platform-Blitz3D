; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass PathFinderGraphHackVisitorFactory extends PathFinderGraphVisitorFactoryBase
; jfield PathFinderGraphHackVisitorFactory edgeMinimum minPathWeight maxPathWeight
Global PathFinderGraphHackVisitorFactory__sinit% = 0
Function PathFinderGraphHackVisitorFactory__clinit%()
    If (PathFinderGraphHackVisitorFactory__sinit <> 0) Then
        Return 0
    EndIf
    PathFinderGraphHackVisitorFactory__sinit = 1
    PathFinderGraphVisitorFactoryBase__clinit()
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitorFactory__init_3%(this%, p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local l_edgeMinimum%, l_minPathWeight%, l_maxPathWeight%
    l_edgeMinimum = p_edgeMinimum
    l_minPathWeight = p_minPathWeight
    l_maxPathWeight = p_maxPathWeight
    PathFinderGraphVisitorFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinderGraphHackVisitorFactory__initFields(this)
    PathFinderGraphHackVisitorFactory__uset_edgeMinimum(this, l_edgeMinimum)
    PathFinderGraphHackVisitorFactory__uset_minPathWeight(this, l_minPathWeight)
    PathFinderGraphHackVisitorFactory__uset_maxPathWeight(this, l_maxPathWeight)
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitorFactory__new_3%(p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local this%
    PathFinderGraphHackVisitorFactory__clinit()
    this = jnew(jcid_PathFinderGraphHackVisitorFactory, jsize_PathFinderGraphHackVisitorFactory)
    PathFinderGraphHackVisitorFactory__init_3(this, p_edgeMinimum, p_minPathWeight, p_maxPathWeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFinderGraphHackVisitorFactory__m_getInstance_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    Return PathFinderGraphHackVisitor__new_4(l_geographicMapInterface, PathFinderGraphHackVisitorFactory__uget_edgeMinimum(this), PathFinderGraphHackVisitorFactory__uget_minPathWeight(this), PathFinderGraphHackVisitorFactory__uget_maxPathWeight(this))
    Return 0
    Return 0
End Function

