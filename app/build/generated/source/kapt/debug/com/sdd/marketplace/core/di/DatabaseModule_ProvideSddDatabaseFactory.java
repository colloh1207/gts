package com.sdd.marketplace.core.di;

import android.content.Context;
import com.sdd.marketplace.data.local.SddDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class DatabaseModule_ProvideSddDatabaseFactory implements Factory<SddDatabase> {
  private final Provider<Context> contextProvider;

  public DatabaseModule_ProvideSddDatabaseFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SddDatabase get() {
    return provideSddDatabase(contextProvider.get());
  }

  public static DatabaseModule_ProvideSddDatabaseFactory create(Provider<Context> contextProvider) {
    return new DatabaseModule_ProvideSddDatabaseFactory(contextProvider);
  }

  public static SddDatabase provideSddDatabase(Context context) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSddDatabase(context));
  }
}
