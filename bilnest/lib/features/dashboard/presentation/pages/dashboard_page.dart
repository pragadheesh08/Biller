import 'package:flutter/material.dart';

import '../../../../app/theme/app_custom_colors.dart';


class DashboardPage extends StatelessWidget {
  const DashboardPage({super.key});

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);
    final colors = theme.colorScheme;
    final customColors = theme.extension<AppCustomColors>()!;

    final textTheme = theme.textTheme;

    return Scaffold(
      appBar: AppBar(
        title: Text(
          'Dashboard',
          style: textTheme.titleLarge,
        ),
        actions: [
          IconButton(
            onPressed: () {},
            icon: const Icon(Icons.notifications_outlined),
            tooltip: 'Notifications',
          ),
          const SizedBox(width: 8),
        ],
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.all(24),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Text(
                'Welcome back!',
                style: textTheme.headlineMedium,
              ),
              const SizedBox(height: 8),
              Text(
                'Here is an overview of your activity.',
                style: textTheme.bodyMedium?.copyWith(
                  color: colors.onSurfaceVariant,
                ),
              ),
              const SizedBox(height: 24),

              // Overview cards
              GridView.count(
                crossAxisCount: 2,
                shrinkWrap: true,
                physics: const NeverScrollableScrollPhysics(),
                crossAxisSpacing: 16,
                mainAxisSpacing: 16,
                childAspectRatio: 1.15,
                children: [
                  _DashboardStatCard(
                    title: 'Total Users',
                    value: '1,248',
                    icon: Icons.people_outline,
                    color: colors.primary,
                    textTheme: textTheme,
                  ),
                  _DashboardStatCard(
                    title: 'Active',
                    value: '856',
                    icon: Icons.check_circle_outline,
                    color: customColors.success,
                    textTheme: textTheme,
                  ),
                  _DashboardStatCard(
                    title: 'Pending',
                    value: '32',
                    icon: Icons.pending_outlined,
                    color: customColors.warning,
                    textTheme: textTheme,
                  ),
                  _DashboardStatCard(
                    title: 'Issues',
                    value: '08',
                    icon: Icons.error_outline,
                    color: colors.error,
                    textTheme: textTheme,
                  ),
                ],
              ),

              const SizedBox(height: 32),

              // Recent activity
              Row(
                mainAxisAlignment: MainAxisAlignment.spaceBetween,
                children: [
                  Text(
                    'Recent Activity',
                    style: textTheme.titleLarge,
                  ),
                  TextButton(
                    onPressed: () {},
                    child: const Text('View all'),
                  ),
                ],
              ),
              const SizedBox(height: 12),

              Card(
                child: Column(
                  children: [
                    _ActivityTile(
                      icon: Icons.person_add_alt_1,
                      title: 'New user registered',
                      subtitle: 'A new user joined the platform',
                      time: 'Just now',
                      color: colors.primary,
                    ),
                    const Divider(height: 1),
                    _ActivityTile(
                      icon: Icons.check_circle_outline,
                      title: 'Task completed',
                      subtitle: 'A pending task was completed',
                      time: '10 min ago',
                      color: customColors.success,
                    ),
                    const Divider(height: 1),
                    _ActivityTile(
                      icon: Icons.warning_amber_outlined,
                      title: 'Attention required',
                      subtitle: 'An item needs your attention',
                      time: '1 hour ago',
                      color: customColors.warning,
                    ),
                  ],
                ),
              ),

              const SizedBox(height: 32),

              // Placeholder section
              Text(
                'Quick Actions',
                style: textTheme.titleLarge,
              ),
              const SizedBox(height: 12),

              Card(
                child: Padding(
                  padding: const EdgeInsets.all(20),
                  child: Row(
                    children: [
                      Icon(
                        Icons.dashboard_customize_outlined,
                        size: 32,
                        color: colors.onSurfaceVariant,
                      ),
                      const SizedBox(width: 16),
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(
                              'More features coming soon',
                              style: textTheme.titleMedium,
                            ),
                            const SizedBox(height: 4),
                            Text(
                              'Your dashboard tools will appear here.',
                              style: textTheme.bodySmall?.copyWith(
                                color: colors.onSurfaceVariant,
                              ),
                            ),
                          ],
                        ),
                      ),
                    ],
                  ),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _DashboardStatCard extends StatelessWidget {
  const _DashboardStatCard({
    required this.title,
    required this.value,
    required this.icon,
    required this.color,
    required this.textTheme,
  });

  final String title;
  final String value;
  final IconData icon;
  final Color color;
  final TextTheme textTheme;

  @override
  Widget build(BuildContext context) {
    return Card(
      child: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          mainAxisAlignment: MainAxisAlignment.spaceBetween,
          children: [
            Icon(icon, color: color, size: 28),
            Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(value, style: textTheme.headlineSmall),
                const SizedBox(height: 4),
                Text(
                  title,
                  style: textTheme.bodyMedium?.copyWith(
                    color: Theme.of(context).colorScheme.onSurfaceVariant,
                  ),
                ),
              ],
            ),
          ],
        ),
      ),
    );
  }
}

class _ActivityTile extends StatelessWidget {
  const _ActivityTile({
    required this.icon,
    required this.title,
    required this.subtitle,
    required this.time,
    required this.color,
  });

  final IconData icon;
  final String title;
  final String subtitle;
  final String time;
  final Color color;

  @override
  Widget build(BuildContext context) {
    final theme = Theme.of(context);

    return ListTile(
      leading: CircleAvatar(
        backgroundColor: color.withValues(alpha: 0.12),
        child: Icon(icon, color: color),
      ),
      title: Text(title, style: theme.textTheme.titleSmall),
      subtitle: Text(
        subtitle,
        style: theme.textTheme.bodySmall?.copyWith(
          color: theme.colorScheme.onSurfaceVariant,
        ),
      ),
      trailing: Text(
        time,
        style: theme.textTheme.labelSmall?.copyWith(
          color: theme.colorScheme.onSurfaceVariant,
        ),
      ),
    );
  }
}
