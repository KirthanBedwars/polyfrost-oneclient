
package net.kyori.blossom;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.List;
import java.util.Map;
import org.gradle.api.Project;

/**
 * The Blossom extension.
 */
public class BlossomExtension {
  /**
   * A collection of replacements to perform globally.
   */
  private final Map<String, Object> tokenReplacementsGlobal = Maps.newHashMap();
  /**
   * A list of locations to perform global replacements.
   */
  private final List<String> tokenReplacementsGlobalLocations = Lists.newArrayList();
  /**
   * A collection of replacements to perform for each file.
   */
  private final Multimap<String, Map<String, Object>> tokenReplacementsByFile = HashMultimap.create();
  /**
   * The project this extension is for.
   */
  protected transient Project project;

  /**
   * Creates a new {@link BlossomExtension}.
   *
   * @param blossom blossom instance
   */
  public BlossomExtension(final Blossom blossom) {
    this.project = blossom.getProject();
  }

  /**
   * Replace a token.
   *
   * @param token       The token
   * @param replacement The replacement
   */
  public void replaceToken(final Object token, final Object replacement) {
    this.tokenReplacementsGlobal.put(token.toString(), replacement);
  }

  /**
   * Replaces a map of tokens, where the map key is the 'token'
   * and the corresponding value is the 'replacement'.
   *
   * @see #replaceToken(Object, Object)
   */
  public void replaceToken(final Map<Object, Object> map) {
    for(final Map.Entry<Object, Object> entry : map.entrySet()) {
      this.replaceToken(entry.getKey(), entry.getValue());
    }
  }

  /**
   * Add a location where global tokens should be performed.
   *
   * @param location The location
   */
  public void replaceTokenIn(final String location) {
    this.tokenReplacementsGlobalLocations.add(location);
  }

  /**
   * Replace a token in a specific file.
   *
   * @param token       The token
   * @param replacement The replacement
   * @param file        The file
   */
  public void replaceToken(final Object token, final Object replacement, final Object file) {
    this.tokenReplacementsByFile.put(file.toString(), ImmutableMap.of(token.toString(), replacement));
  }

  /**
   * Gets the global token replacements.
   *
   * @return The global token replacements
   */
  public Map<String, Object> getTokenReplacementsGlobal() {
    return this.tokenReplacementsGlobal;
  }

  /**
   * Gets the global token replacement locations.
   *
   * @return The global token replacement locations
   */
  public List<String> getTokenReplacementsGlobalLocations() {
    return this.tokenReplacementsGlobalLocations;
  }

  /**
   * Gets the by-file token replacements.
   *
   * @return The by-file token replacements
   */
  public Multimap<String, Map<String, Object>> getTokenReplacementsByFile() {
    return this.tokenReplacementsByFile;
  }
}
