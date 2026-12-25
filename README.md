# TNTWatch
一个小插件，配合CoreProtect以便进一步查询TNT的使用信息。

CoreProtect 本身不记录 TNT 矿车的放置：数据库的实体表里只有一条带 minecart 类型编号的记录，无法区分普通矿车和 TNT 矿车。

因此我和DSH写了一个轻量插件 TntWatch v1.0 来补这个空缺：

监听 EntityPlaceEvent，实体类型为 TNT_MINECART 时记录

同时监听右键使用 TNT_MINECART 物品，并加 300ms 去重

输出到Minecraft实例的 /logs/tntwatch.log，格式为 时间|类型|玩家|事件|X|Y|Z

---
## 适用版本
Minecraft Server 1.21.11及以上，但不能保证是否可以用到。

请注意：此项目需要配合CoreProtect插件使用，没有它将无法使用。

适用于Spigot和Paper两个服务器分支。

不适用于基岩版（BDS）


## 许可协议
MIT License

分发此内容的时候，请注明原作者及出处。

此插件由AI辅助生成。
